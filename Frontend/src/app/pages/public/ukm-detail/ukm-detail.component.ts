import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { OrganisasiService, OrganisasiView } from '../../../services/organisasi.service';

@Component({
  selector: 'app-ukm-detail',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './ukm-detail.component.html',
  styleUrls: [],
})
export class UkmDetailComponent implements OnInit {
  ukm: OrganisasiView | undefined;
  loading = true;
  error = '';
  lainnya: OrganisasiView[] = [];

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private orgService: OrganisasiService,
  ) {}

  ngOnInit(): void {
    const ukmId = this.route.snapshot.paramMap.get('id');
    if (ukmId) {
      const id = Number(ukmId);
      if (Number.isNaN(id)) {
        this.router.navigate(['/ukm-page']);
        return;
      }
      this.loadDetail(id);
    } else {
      this.router.navigate(['/ukm-page']);
    }
  }

  loadDetail(id: number): void {
    this.loading = true;
    this.error = '';
    this.orgService.getById(id).subscribe({
      next: (data) => {
        this.ukm = this.orgService.toView(data);
        this.loadLainnya(id);
        this.loading = false;
      },
      error: () => {
        this.error = 'Organisasi tidak ditemukan.';
        this.loading = false;
      },
    });
  }

  loadLainnya(excludeId: number): void {
    this.orgService.list().subscribe({
      next: (data) => {
        this.lainnya = data
          .filter((o) => o.id !== excludeId)
          .slice(0, 3)
          .map((o) => this.orgService.toView(o));
      },
      error: () => {
        this.lainnya = [];
      },
    });
  }
}
