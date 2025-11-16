import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MatTableModule } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatSelectModule } from '@angular/material/select';
import { MatListModule } from '@angular/material/list';
import { MatDividerModule } from '@angular/material/divider';
import { ConferenceService } from '../../services/conference.service';
import { Conference } from '../../model/Conference';

@Component({
  selector: 'app-conference',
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
    MatSelectModule,
    MatListModule,
    MatDividerModule
  ],
  templateUrl: './conference.component.html',
  styleUrl: './conference.component.css'
})
export class ConferenceComponent implements OnInit {
  conferences: Conference[] = [];
  displayedColumns: string[] = ['id', 'title', 'type', 'date', 'duration', 'numberOfRegistrants', 'score', 'actions'];

  showForm = false;
  showDetails = false;
  isEditMode = false;
  currentConference: Conference = this.getEmptyConference();
  selectedConference: Conference | null = null;

  constructor(
    private conferenceService: ConferenceService,
    private snackBar: MatSnackBar
  ) {}

  ngOnInit(): void {
    this.loadConferences();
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
    this.showDetails = false;
    this.currentConference = this.getEmptyConference();
    this.showForm = true;
  }

  openEditForm(conference: Conference): void {
    this.isEditMode = true;
    this.showDetails = false;
    this.currentConference = { ...conference };
    this.showForm = true;
  }

  openDetails(conference: Conference): void {
    this.conferenceService.getConferenceById(conference.id).subscribe({
      next: (fullConference) => {
        this.selectedConference = fullConference;
        this.showForm = false;
        this.showDetails = true;
      },
      error: (error) => {
        this.showMessage('Error loading conference details: ' + error.message);
      }
    });
  }

  closeDetails(): void {
    this.showDetails = false;
    this.selectedConference = null;
  }

  cancelForm(): void {
    this.showForm = false;
    this.currentConference = this.getEmptyConference();
  }

  saveConference(): void {
    if (this.isEditMode) {
      this.conferenceService.updateConference(this.currentConference.id, this.currentConference).subscribe({
        next: () => {
          this.showMessage('Conference updated successfully');
          this.loadConferences();
          this.cancelForm();
        },
        error: (error) => {
          this.showMessage('Error updating conference: ' + error.message);
        }
      });
    } else {
      const { id, ...conferenceData } = this.currentConference;
      this.conferenceService.addConference(conferenceData as Conference).subscribe({
        next: () => {
          this.showMessage('Conference added successfully');
          this.loadConferences();
          this.cancelForm();
        },
        error: (error) => {
          this.showMessage('Error adding conference: ' + error.message);
        }
      });
    }
  }

  deleteConference(id: number): void {
    if (confirm('Are you sure you want to delete this conference?')) {
      this.conferenceService.deleteConference(id).subscribe({
        next: () => {
          this.showMessage('Conference deleted successfully');
          this.loadConferences();
        },
        error: (error) => {
          this.showMessage('Error deleting conference: ' + error.message);
        }
      });
    }
  }

  getEmptyConference(): Conference {
    return {
      id: 0,
      title: '',
      type: '',
      date: new Date(),
      duration: 0,
      numberOfRegistrants: 0,
      score: 0,
      keynotesIds: [],
      keynotes: []
    };
  }

  showMessage(message: string): void {
    this.snackBar.open(message, 'Close', {
      duration: 3000,
      horizontalPosition: 'center',
      verticalPosition: 'top'
    });
  }
}
