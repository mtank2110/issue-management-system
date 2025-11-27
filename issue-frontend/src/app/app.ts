import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { IssueService } from './issue'; 
import { HttpClientModule } from '@angular/common/http';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule, HttpClientModule],
  templateUrl: './app.html',
  styleUrl: './app.css' 
})
export class AppComponent implements OnInit {
  allIssues: any[] = [];     // Stores all data from DB
  filteredIssues: any[] = []; // Stores what is shown on screen
  
  // Filters
  filterPriority: string = 'All';
  filterStatus: string = 'All';

  // Form Model
  issueObj = {
    id: 0,
    title: '',
    description: '',
    priority: 'Low',
    status: 'Open',
    assignee: ''
  };

  isEditing: boolean = false;

  constructor(private issueService: IssueService) {}

  ngOnInit() {
    this.loadIssues();
  }

  loadIssues() {
    this.issueService.getIssues().subscribe({
      next: (data) => {
        this.allIssues = data;
        this.applyFilter(); // Apply filters immediately after loading
      },
      error: (e) => console.error('Error:', e)
    });
  }

  // Filter Logic
  applyFilter() {
    this.filteredIssues = this.allIssues.filter(item => {
      const matchPriority = this.filterPriority === 'All' || item.priority === this.filterPriority;
      const matchStatus = this.filterStatus === 'All' || item.status === this.filterStatus;
      return matchPriority && matchStatus;
    });
  }

  // Save (Handles Create AND Update)
  saveIssue() {
    if(!this.issueObj.title) {
      alert("Title is required");
      return;
    }

    if (this.isEditing) {
      // Update logic
      this.issueService.updateIssue(this.issueObj).subscribe(() => {
        this.loadIssues();
        this.resetForm();
      });
    } else {
      // Create logic
      this.issueService.createIssue(this.issueObj).subscribe(() => {
        this.loadIssues();
        this.resetForm();
      });
    }
  }

  // Edit Button Clicked
  onEdit(item: any) {
    this.issueObj = { ...item }; // Copy object to form
    this.isEditing = true;
  }

  // Delete Button Clicked
  onDelete(id: number) {
    if(confirm("Are you sure you want to delete?")) {
      this.issueService.deleteIssue(id).subscribe(() => {
        this.loadIssues();
      });
    }
  }

  resetForm() {
    this.issueObj = { id: 0, title: '', description: '', priority: 'Low', status: 'Open', assignee: '' };
    this.isEditing = false;
  }
}