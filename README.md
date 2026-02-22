# FMDC Mobile Information Application

## Project Overview

FMDC Mobile Information Application is an Android-based mobile
application designed to provide structured access to information,
events, notable individuals, governance data, maps, and multimedia
content through an intuitive and user-friendly interface.

The application integrates multiple activities, adapters, and data
models to deliver organized content navigation and interactive user
experiences.

------------------------------------------------------------------------

## Core Features

### 1. Splash Screen

-   Initial loading interface
-   Smooth transition to main menu

### 2. Main Navigation

-   Centralized menu system
-   Structured activity-based navigation

### 3. Events Module

-   Displays event listings
-   Detailed event information view

### 4. Governors / Notable People Module

-   Organized list of individuals
-   Detailed profile view
-   RecyclerView-based implementation

### 5. Bookmark System

-   Save and manage bookmarked items
-   Persistent user interaction tracking

### 6. Image Viewer

-   Full-screen image display
-   Image pager functionality
-   Zoom and enhanced viewing support

### 7. Map Integration

-   Interactive photo map
-   Marker-based location information
-   Custom map photo view handling

### 8. Settings Module

-   Application configuration
-   User preferences management

------------------------------------------------------------------------

## System Architecture

The application follows a modular Android architecture consisting of:

-   Activities for UI screens
-   Adapters for list handling (RecyclerView/ViewPager)
-   Data models for structured content management
-   Custom Views for interactive elements
-   Intent-based navigation between modules

Key Components Include:

-   MainActivity
-   SplashActivity
-   MenuActivity
-   EventsActivity
-   GovernorsActivity
-   NotablePeopleActivity
-   DetailActivity
-   InfoDetailActivity
-   BookmarkActivity
-   SettingsActivity
-   ImageViewerActivity
-   ImagePagerAdapter
-   PersonAdapter
-   PersonItem
-   MarkerInfo
-   MapPhotoView

------------------------------------------------------------------------

## Technologies Used

-   Java
-   Android SDK
-   RecyclerView
-   ViewPager / PagerAdapter
-   Custom Views
-   Android Intents
-   Activity Lifecycle Management

------------------------------------------------------------------------

## Requirements

-   Android Studio (latest stable version recommended)
-   Minimum SDK version as defined in project configuration
-   Gradle build system

------------------------------------------------------------------------

## How to Run

1.  Clone or download the repository.
2.  Open the project in Android Studio.
3.  Allow Gradle to sync dependencies.
4.  Connect an Android device or use an emulator.
5.  Build and run the application.

------------------------------------------------------------------------

## Project Purpose

This project demonstrates structured Android development using
activity-based navigation, adapter patterns, data modeling, and
multimedia handling. It emphasizes clean UI design, modular
architecture, and organized data presentation.

------------------------------------------------------------------------

## Author

Developed as an academic and practical Android application project.
