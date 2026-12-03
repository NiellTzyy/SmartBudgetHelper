# Smart Budget Helper

## ICT602 Mobile Technology and Development Individual Assignment

### Project Overview

Smart Budget Helper is an Android application developed to help users manage monthly finances by calculating their remaining balance after deducting rental and food expenses.

The application evaluates the user's financial condition and provides recommendations based on the remaining balance.

---

# Problem Statement

Many students face difficulties in managing their monthly allowance effectively.

After paying rent and purchasing food, students often do not know whether their remaining balance is sufficient for other expenses.

This application helps users analyse their financial condition and encourages better budgeting habits.

---

# Objectives

- Calculate monthly remaining balance.
- Determine financial status based on expenses.
- Provide spending recommendations.
- Store calculation history using SharedPreferences.
- Allow users to share budgeting results.

---

# Features

## Budget Calculation

Formula:

Balance = Allowance - Rent - Food Expenses

---

## Financial Status Detection

### Critical

Balance less than RM100

Recommendation:

Reduce spending immediately.

---

### Moderate

Balance between RM100 and RM300

Recommendation:

Control your expenses.

---

### Good

Balance more than RM300

Recommendation:

Save extra money every month.

---

## Input Validation

The application prevents:

- Empty input fields
- Invalid numeric values

Error messages are displayed for invalid inputs.

---

## SharedPreferences Storage

Stores:

- Latest balance
- Financial status
- Recommendation
- Last 3 calculation records

---

## Budget History

Users can view:

- Latest result
- Previous calculations
- Recommendation history

---

## Share Result

Users can share financial results using Android Share Intent.

Supported applications include:

- WhatsApp
- Telegram
- Gmail
- Other Android applications

---

## About Screen

Displays:

- Application information
- Features
- Student information
- GitHub repository link

---

# Technologies Used

- Kotlin
- Android Studio
- SharedPreferences
- Android Intent
- Material Components

---

# Installation Guide

1. Download or clone the repository.

2. Open Android Studio.

3. Select:

File → Open

4. Open the project folder.

5. Wait for Gradle Sync.

6. Connect Android Emulator or Android Device.

7. Click Run.

---

# Application Screens

## Main Screen

Description:

Users enter allowance, rent and food expenses.

Screenshot:

<img width="475" height="1070" alt="Screenshot 2026-12-03 000242" src="https://github.com/user-attachments/assets/d48ff1ef-2147-4305-867a-1f816b65ffc5" />



---

## Result Screen

Description:

Displays balance, status and recommendation.

Screenshot:

<img width="468" height="1067" alt="Screenshot 2026-12-03 000352" src="https://github.com/user-attachments/assets/001d1a88-39b1-47da-93b2-425d8f6bb08b" />




---

## History Screen

Description:

Displays latest result and calculation history.

Screenshot:

<img width="467" height="1065" alt="Screenshot 2026-12-03 000428" src="https://github.com/user-attachments/assets/aa1711d7-b051-495a-9d30-452f0c9658a5" />



---

## About Screen

Description:

Displays project and student information.

Screenshot:

<img width="462" height="1061" alt="Screenshot 2026-12-03 000516" src="https://github.com/user-attachments/assets/68debe38-9fbb-46fc-baae-9ce087746962" />



---

# Testing

## Normal Test Cases

### Test Case 1

Input

Allowance = RM1000

Rent = RM300

Food = RM400

Expected Result

Balance = RM300

Status = Moderate

Recommendation = Control your expenses

Result

PASS

---

### Test Case 2

Input

Allowance = RM2000

Rent = RM500

Food = RM500

Expected Result

Balance = RM1000

Status = Good

Recommendation = Save extra money every month

Result

PASS

---

### Test Case 3

Input

Allowance = RM800

Rent = RM300

Food = RM450

Expected Result

Balance = RM50

Status = Critical

Recommendation = Reduce spending immediately

Result

PASS

---

### Test Case 4

Input

Allowance = RM1500

Rent = RM700

Food = RM500

Expected Result

Balance = RM300

Status = Moderate

Recommendation = Control your expenses

Result

PASS

---

## Boundary Test Cases

### Test Case 5

Input

Allowance = RM100

Rent = RM0

Food = RM0

Expected Result

Balance = RM100

Status = Moderate

Recommend = Control your expenses

Result

PASS

---

### Test Case 6

Input

Allowance = RM0

Rent = RM0

Food = RM0

Expected Result

Balance = RM0

Status = Critical

Recommend : Reduce spending immediately

Result

PASS

---

## Invalid Test Cases

### Test Case 7

Input

Allowance = RM1000

Rent = empty

Food = RM300

Expected Result

The error message 
"Please enter 
rent amount" is 
displayed under 
the Monthly 
Allowance field 
with a red 
exclamation 
mark.

Result

PASS

---

### Test Case 8

Input

Allowance = empty

Rent = RM100

Food = RM100

Expected Result

The error message 
"Please enter 
monthly 
allowance" is 
displayed under 
the Monthly 
Allowance field 
with a red 
exclamation 
mark.

Result

PASS

---

# Future Improvements

- Dark Mode Support
- Monthly Expense Categories
- Budget Charts and Reports
- Firebase Database Integration
- PDF Report Export

---

# GitHub Repository

Repository Link:

https://github.com/NiellTzyy/SmartBudgetHelper

---

# Student Information

Name: [MUHAMMAD DANIAL ISKANDAR BIN MOHAMAD ALI]

Student ID: [2025216442]

Group: [CS2703B1]

Programme: CS270

Course: ICT602 Mobile Technology and Development

---

# Copyright

© 2026 Smart Budget Helper

Developed for ICT602 Mobile Technology and Development.
