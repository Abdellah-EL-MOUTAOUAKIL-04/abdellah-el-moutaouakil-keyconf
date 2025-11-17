import { Routes } from '@angular/router';
import {ConferenceComponent} from './components/conference/conference.component';
import {KeynoteComponent} from './components/keynote/keynote.component';
import {ReviewComponent} from './components/review/review.component';
import {AuthGuard} from './guards/auth.guard';

export const routes: Routes = [
  { path: '', redirectTo: '/conference', pathMatch: 'full' },
  {path:"conference", component: ConferenceComponent,canActivate:[AuthGuard],data:{roles:['USER']}},
  {path:"keynote", component: KeynoteComponent,canActivate:[AuthGuard],data:{roles:['ADMIN']}},
  {path:"review",component: ReviewComponent,canActivate:[AuthGuard],data:{roles:['USER']}},
];
