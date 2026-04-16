import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { StudentService } from '../student.service';

@Component({
  selector: 'app-students',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './students.component.html',
  styleUrls: ['./students.component.css']
})
export class StudentsComponent implements OnInit {

  students: any[] = [];

  student = {
    id: 0,
    name: '',
    rollno: '',
    phone: '',
    email: '',
    branch: ''
  };

  isEdit = false;
  editId: number | null = null;

  constructor(private service: StudentService) {}

  ngOnInit() {
    this.loadStudents();
  }

  loadStudents() {
    this.service.getStudents().subscribe(data => {
      this.students = data;
    });
  }

  addOrUpdateStudent() {

    if (this.isEdit && this.editId !== null) {

      this.service.updateStudent(this.editId, this.student).subscribe(() => {
        this.loadStudents();
        this.resetForm();
      });

    } else {

      this.service.addStudent(this.student).subscribe(() => {
        this.loadStudents();
        this.resetForm();
      });

    }
  }

  editStudent(s: any) {
    this.student = { ...s };
    this.isEdit = true;
    this.editId = s.id;

    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  deleteStudent(id: number) {
    this.service.deleteStudent(id).subscribe(() => {
      this.loadStudents();
    });
  }

  resetForm() {
    this.student = {
      id: 0,
      name: '',
      rollno: '',
      phone: '',
      email: '',
      branch: ''
    };
    this.isEdit = false;
    this.editId = null;
  }

}