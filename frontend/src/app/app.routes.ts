import { Routes } from '@angular/router';
import {ConferenceComponent} from './components/conference/conference.component';
import {KeynoteComponent} from './components/keynote/keynote.component';
import {ReviewComponent} from './components/review/review.component';

export const routes: Routes = [
  { path: '', redirectTo: '/conference', pathMatch: 'full' },
  {path:"conference", component: ConferenceComponent},
  {path:"keynote", component: KeynoteComponent},
  {path:"review",component: ReviewComponent},
];
