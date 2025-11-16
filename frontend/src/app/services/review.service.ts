import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../environments/environment';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import { Review } from '../model/Review';

@Injectable({
  providedIn: 'root',
})
export class ReviewService {
  private apiUrl = environment.apiUrl + '/conference-service/reviews';

  constructor(private http: HttpClient) {}

  // 🔹 Get all reviews
  getReviews(): Observable<Review[]> {
    return this.http.get<any>(this.apiUrl).pipe(
      map(response => response._embedded?.reviews || [])
    );
  }

  // 🔹 Get review by ID
  getReviewById(id: number): Observable<Review> {
    return this.http.get<Review>(`${this.apiUrl}/${id}`);
  }

  // 🔹 Create review
  createReview(review: Review): Observable<Review> {
    return this.http.post<Review>(this.apiUrl, review);
  }

  // 🔹 Update review
  updateReview(id: number, review: Review): Observable<Review> {
    return this.http.put<Review>(`${this.apiUrl}/${id}`, review);
  }

  // 🔹 Delete review
  deleteReview(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
