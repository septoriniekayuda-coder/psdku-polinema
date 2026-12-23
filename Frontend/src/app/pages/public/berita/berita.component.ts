import { CommonModule } from '@angular/common';
import { Component, OnDestroy, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';
import { Informasi } from '../../../models/informasi.model';
import { InformasiService } from '../../../services/informasi.service';

interface CategoryPill {
  value: string;
  label: string;
}

@Component({
  selector: 'app-berita',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './berita.component.html',
  styleUrl: './berita.component.css',
})
export class BeritaPageComponent implements OnInit, OnDestroy {
  searchQuery = '';
  selectedCategory = 'SEMUA';
  loading = false;
  errorMessage = '';

  items: Informasi[] = [];
  currentPage = 1;
  pageSize = 6;
  totalPages = 0;
  totalElements = 0;

  categories: CategoryPill[] = [
    { value: 'SEMUA', label: 'Semua' },
    { value: 'AKADEMIK', label: 'Akademik' },
    { value: 'KEMAHASISWAAN', label: 'Kemahasiswaan' },
    { value: 'BEASISWA', label: 'Beasiswa' },
    { value: 'UMUM', label: 'Umum' },
  ];

  private searchTimer: ReturnType<typeof setTimeout> | null = null;

  constructor(private informasiService: InformasiService) {}

  ngOnInit(): void {
    this.loadNews(1);
  }

  ngOnDestroy(): void {
    if (this.searchTimer) clearTimeout(this.searchTimer);
  }

  loadNews(page = this.currentPage): void {
    this.loading = true;
    this.errorMessage = '';
    this.informasiService
      .getPublic({
        q: this.searchQuery.trim() || undefined,
        kategori: this.selectedCategory === 'SEMUA' ? undefined : this.selectedCategory,
        page: page - 1,
        size: this.pageSize,
      })
      .subscribe({
        next: (res) => {
          this.items = res.content;
          this.currentPage = res.page + 1;
          this.totalPages = res.totalPages;
          this.totalElements = res.totalElements;
          this.loading = false;
        },
        error: () => {
          this.items = [];
          this.totalPages = 0;
          this.totalElements = 0;
          this.loading = false;
          this.errorMessage = 'Gagal memuat berita. Silakan coba lagi.';
        },
      });
  }

  selectCategory(category: string): void {
    if (this.selectedCategory === category) return;
    this.selectedCategory = category;
    this.loadNews(1);
  }

  onSearchInput(): void {
    if (this.searchTimer) clearTimeout(this.searchTimer);
    this.searchTimer = setTimeout(() => this.loadNews(1), 350);
  }

  resetFilters(): void {
    this.searchQuery = '';
    this.selectedCategory = 'SEMUA';
    this.loadNews(1);
  }

  goToPage(page: number): void {
    if (page < 1 || page > this.totalPages || page === this.currentPage || this.loading) return;
    this.loadNews(page);
    if (typeof window !== 'undefined') window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  pages(): number[] {
    return Array.from({ length: this.totalPages }, (_, i) => i + 1);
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

  cardHoverClass(kategori: string): string {
    const map: Record<string, string> = {
      AKADEMIK: 'hover:border-orange-400',
      KEMAHASISWAAN: 'hover:border-orange-400',
      BEASISWA: 'hover:border-emerald-400',
      UMUM: 'hover:border-orange-400',
    };
    return map[kategori] ?? map['UMUM'];
  }

  titleHoverClass(kategori: string): string {
    return kategori === 'BEASISWA' ? 'group-hover:text-emerald-700' : 'group-hover:text-orange-600';
  }

  deadlineBadgeClass(kategori: string): string {
    return kategori === 'BEASISWA'
      ? 'bg-emerald-50 text-emerald-700 border-emerald-200'
      : 'bg-orange-50 text-orange-700 border-orange-200';
  }

  excerpt(item: Informasi): string {
    const source = item.ringkasan?.trim() || this.stripHtml(item.konten);
    if (source.length <= 150) return source;
    return source.substring(0, 150).trimEnd() + '...';
  }

  imageUrl(item: Informasi): string {
    const path = item.gambar?.trim();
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

  formatDeadline(dateStr?: string | null): string {
    return this.formatDate(dateStr);
  }

  private stripHtml(html: string): string {
    return (html || '').replace(/<[^>]*>?/gm, ' ').replace(/\s+/g, ' ').trim();
  }
}
