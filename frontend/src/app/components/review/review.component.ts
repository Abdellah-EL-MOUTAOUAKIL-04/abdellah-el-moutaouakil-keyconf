import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MatTableModule, MatTableDataSource } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatSelectModule } from '@angular/material/select';
import { ReviewService } from '../../services/review.service';
import { ConferenceService } from '../../services/conference.service';
import { Review } from '../../model/Review';
import { Conference } from '../../model/Conference';

@Component({
  selector: 'app-review',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    MatTableModule,
    MatButtonModule,
    MatIconModule,
    MatCardModule,
    MatFormFieldModule,
    MatInputModule,
    MatSnackBarModule,
    MatDatepickerModule,
    MatNativeDateModule,
    MatSelectModule
  ],
  templateUrl: './review.component.html',
  styleUrl: './review.component.css'
})
export class ReviewComponent implements OnInit {
  dataSource = new MatTableDataSource<Review>([]);
  conferences: Conference[] = [];
  displayedColumns: string[] = ['id', 'conference', 'date', 'text', 'stars', 'actions'];

  showForm = false;
  isEditMode = false;
  currentReview: Review = this.getEmptyReview();

  constructor(
    private reviewService: ReviewService,
    private conferenceService: ConferenceService,
    private snackBar: MatSnackBar
  ) {}

  ngOnInit(): void {
    this.loadReviews();
    this.loadConferences();
  }

  loadReviews(): void {
    this.reviewService.getReviews().subscribe({
      next: (data) => {
        this.dataSource.data = data || [];
      },
      error: (error) => {
        this.showMessage('Error loading reviews: ' + error.message);
      }
    });
  }

  loadConferences(): void {
    this.conferenceService.getConferences().subscribe({
      next: (data) => {
        this.conferences = data;
      },
      error: (error) => {
        this.showMessage('Error loading conferences: ' + error.message);
      }
    });
  }

  openAddForm(): void {
    this.isEditMode = false;
    this.currentReview = this.getEmptyReview();
    this.showForm = true;
  }

  openEditForm(review: Review): void {
    this.isEditMode = true;
    this.currentReview = { ...review };
    this.showForm = true;
  }

  cancelForm(): void {
    this.showForm = false;
    this.currentReview = this.getEmptyReview();
  }

  saveReview(): void {
    if (this.isEditMode) {
      this.reviewService.updateReview(this.currentReview.id, this.currentReview).subscribe({
        next: () => {
          this.showMessage('Review updated successfully');
          this.loadReviews();
          this.cancelForm();
        },
        error: (error) => {
          this.showMessage('Error updating review: ' + error.message);
        }
      });
    } else {
      const { id, ...reviewData } = this.currentReview;
      this.reviewService.createReview(reviewData as Review).subscribe({
        next: () => {
          this.showMessage('Review added successfully');
          this.loadReviews();
          this.cancelForm();
        },
        error: (error) => {
          this.showMessage('Error adding review: ' + error.message);
        }
      });
    }
  }

  deleteReview(id: number): void {
    if (confirm('Are you sure you want to delete this review?')) {
      this.reviewService.deleteReview(id).subscribe({
        next: () => {
          this.showMessage('Review deleted successfully');
          this.loadReviews();
        },
        error: (error) => {
          this.showMessage('Error deleting review: ' + error.message);
        }
      });
    }
  }

  getEmptyReview(): Review {
    return {
      id: 0,
      date: new Date(),
      text: '',
      stars: 0,
      conference: {} as Conference
    };
  }

  getConferenceName(review: Review): string {
    return review.conference?.title || 'N/A';
  }

  showMessage(message: string): void {
    this.snackBar.open(message, 'Close', {
      duration: 3000,
      horizontalPosition: 'center',
      verticalPosition: 'top'
    });
  }
}
