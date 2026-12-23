import { CommonModule, isPlatformBrowser } from '@angular/common';
import { ChangeDetectorRef, Component, Inject, OnInit, PLATFORM_ID, ViewEncapsulation } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { Informasi } from '../../../../models/informasi.model';
import { InformasiService } from '../../../../services/informasi.service';

@Component({
  selector: 'app-detail',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './detail.component.html',
  styleUrls: ['./detail.component.css'],
  encapsulation: ViewEncapsulation.None,
})
export class BeritaDetailComponent implements OnInit {
  slug = '';
  news: Informasi | null = null;
  related: Informasi[] = [];
  loading = true;
  errorMessage = '';

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private informasiService: InformasiService,
    private cdr: ChangeDetectorRef,
    @Inject(PLATFORM_ID) private platformId: Object,
  ) {}

  ngOnInit(): void {
    this.route.params.subscribe((params) => {
      this.slug = params['slug'];
      this.loadDetail();
    });
  }

  loadDetail(): void {
    this.loading = true;
    this.errorMessage = '';
    this.news = null;
    this.related = [];

    this.informasiService.getBySlug(this.slug).subscribe({
      next: (res) => {
        this.news = res;
        this.loading = false;
        this.cdr.detectChanges();
        if (isPlatformBrowser(this.platformId)) {
          this.informasiService.incrementView(res.id).subscribe({
            next: (viewRes) => {
              if (this.news && viewRes?.view != null) this.news.view = viewRes.view;
            },
          });
        }
        this.loadRelated(res);
      },
      error: () => {
        this.loading = false;
        this.errorMessage = 'Berita atau pengumuman tidak ditemukan.';
        this.cdr.detectChanges();
      },
    });
  }

  loadRelated(current: Informasi): void {
    this.informasiService.getPublic({ size: 4 }).subscribe({
      next: (res) => {
        this.related = res.content.filter((item) => item.id !== current.id).slice(0, 3);
      },
      error: () => {
        this.related = [];
      },
    });
  }

  categoryLabel(kategori: string): string {
    const map: Record<string, string> = {
      AKADEMIK: 'Akademik',
      KEMAHASISWAAN: 'Kemahasiswaan',
      BEASISWA: 'Beasiswa',
      UMUM: 'Umum',
    };
    return map[kategori] ?? 'Umum';
  }

  categoryBadgeClass(kategori: string): string {
    const map: Record<string, string> = {
      AKADEMIK: 'bg-blue-600 text-white',
      KEMAHASISWAAN: 'bg-purple-600 text-white',
      BEASISWA: 'bg-emerald-600 text-white',
      UMUM: 'bg-slate-600 text-white',
    };
    return map[kategori] ?? map['UMUM'];
  }

  imageUrl(item: Informasi | null): string {
    const path = item?.gambar?.trim();
    if (!path) return 'assets/news/forum_discussion.jpg';
    if (path.startsWith('http://') || path.startsWith('https://') || path.startsWith('/')) return path;
    if (path.startsWith('assets/')) return '/' + path;
    return `/uploads/${path}`;
  }

  onImageError(event: Event): void {
    const img = event.target as HTMLImageElement;
    if (!img.src.includes('assets/news/forum_discussion.jpg')) {
      img.src = 'assets/news/forum_discussion.jpg';
    }
  }

  formatDate(dateStr?: string | null): string {
    if (!dateStr) return '-';
    const date = new Date(dateStr + (dateStr.length === 10 ? 'T00:00:00' : ''));
    if (isNaN(date.getTime())) return dateStr;
    return date.toLocaleDateString('id-ID', { day: 'numeric', month: 'long', year: 'numeric' });
  }

  share(platform: string): void {
    if (!this.news || !isPlatformBrowser(this.platformId)) return;
    const url = encodeURIComponent(window.location.href);
    const text = encodeURIComponent(this.news.judul || '');
    let shareUrl = '';
    switch (platform) {
      case 'facebook':
        shareUrl = `https://www.facebook.com/sharer/sharer.php?u=${url}`;
        break;
      case 'twitter':
        shareUrl = `https://twitter.com/intent/tweet?url=${url}&text=${text}`;
        break;
      case 'whatsapp':
        shareUrl = `https://wa.me/?text=${text}%20${url}`;
        break;
      case 'linkedin':
        shareUrl = `https://www.linkedin.com/sharing/share-offsite/?url=${url}`;
        break;
    }
    if (shareUrl) window.open(shareUrl, '_blank', 'width=600,height=400');
  }

  copyLink(): void {
    if (!isPlatformBrowser(this.platformId)) return;
    navigator.clipboard.writeText(window.location.href).then(() => {
      alert('Link berhasil disalin!');
    });
  }

  goBack(): void {
    this.router.navigate(['/berita']);
  }
}
