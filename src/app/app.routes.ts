import { Routes } from '@angular/router';
import { ApplicationsComponent } from './applications/applications.component';
import { UserProfileComponent } from './user-profile/user-profile.component';
import { canActivateAuthRole } from './guards/auth-role.guard';
import { ForbiddenComponent } from './forbidden/forbidden.component';

export const routes: Routes = [
    {path: "applications", 
    component : ApplicationsComponent,
    canActivate: [canActivateAuthRole],
    data: { role: 'ADMIN' }
},
    { path: 'profile', component: UserProfileComponent },
    { path: 'forbidden', component: ForbiddenComponent }
];
