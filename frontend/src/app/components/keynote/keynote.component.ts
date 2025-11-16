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
import { KeynoteService } from '../../services/keynote.service';
import { Keynote } from '../../model/Keynote';

@Component({
  selector: 'app-keynote',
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
    MatSnackBarModule
  ],
  templateUrl: './keynote.component.html',
  styleUrl: './keynote.component.css'
})
export class KeynoteComponent implements OnInit {
  keynotes: Keynote[] = [];
  displayedColumns: string[] = ['id', 'nom', 'prenom', 'email', 'fonction', 'actions'];

  showForm = false;
  isEditMode = false;
  currentKeynote: Keynote = this.getEmptyKeynote();

  constructor(
    private keynoteService: KeynoteService,
    private snackBar: MatSnackBar
  ) {}

  ngOnInit(): void {
    this.loadKeynotes();
  }

  loadKeynotes(): void {
    this.keynoteService.getKeynotes().subscribe({
      next: (data) => {
        this.keynotes = data;
      },
      error: (error) => {
        this.showMessage('Error loading keynotes: ' + error.message);
      }
    });
  }

  openAddForm(): void {
    this.isEditMode = false;
    this.currentKeynote = this.getEmptyKeynote();
    this.showForm = true;
  }

  openEditForm(keynote: Keynote): void {
    this.isEditMode = true;
    this.currentKeynote = { ...keynote };
    this.showForm = true;
  }

  cancelForm(): void {
    this.showForm = false;
    this.currentKeynote = this.getEmptyKeynote();
  }

  saveKeynote(): void {
    if (this.isEditMode) {
      this.keynoteService.updateKeynote(this.currentKeynote.id, this.currentKeynote).subscribe({
        next: () => {
          this.showMessage('Keynote updated successfully');
          this.loadKeynotes();
          this.cancelForm();
        },
        error: (error) => {
          this.showMessage('Error updating keynote: ' + error.message);
        }
      });
    } else {
      const { id, ...keynoteData } = this.currentKeynote;
      this.keynoteService.addKeynote(keynoteData as Keynote).subscribe({
        next: () => {
          this.showMessage('Keynote added successfully');
          this.loadKeynotes();
          this.cancelForm();
        },
        error: (error) => {
          this.showMessage('Error adding keynote: ' + error.message);
        }
      });
    }
  }

  deleteKeynote(id: number): void {
    if (confirm('Are you sure you want to delete this keynote?')) {
      this.keynoteService.deleteKeynote(id).subscribe({
        next: () => {
          this.showMessage('Keynote deleted successfully');
          this.loadKeynotes();
        },
        error: (error) => {
          this.showMessage('Error deleting keynote: ' + error.message);
        }
      });
    }
  }

  getEmptyKeynote(): Keynote {
    return {
      id: 0,
      nom: '',
      prenom: '',
      email: '',
      fonction: ''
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
