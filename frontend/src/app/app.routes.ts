// import { Routes } from '@angular/router';
// import { ViewProductComponent} from './viewproduct/viewproduct.component';
// import { ViewCartComponent } from './view-cart/view-cart.component';
// import { LoginComponent } from './login/login.component';
// import { SignupComponent } from './signup/signup.component';
// import { authGuard } from './auth.guard';

// export const routes: Routes = [
//     { path: '',  component: ViewProductComponent },
//     { path: 'cart', component: ViewCartComponent },
//     { path: 'login', component: LoginComponent },
//     { path: 'signup', component: SignupComponent },
//     { path: 'viewproduct', component: ViewProductComponent, canActivate: [authGuard] }
// ];


import { Routes } from '@angular/router';
import { ViewProductComponent } from './viewproduct/viewproduct.component';
import { ViewCartComponent } from './view-cart/view-cart.component';
import { LoginComponent } from './login/login.component';
import { SignupComponent } from './signup/signup.component';
import { authGuard } from './auth.guard';
import { MyOrdersComponent } from './my-orders/my-orders.component';

export const routes: Routes = [

  { path: '', redirectTo: 'login', pathMatch: 'full' },

  { path: 'login', component: LoginComponent },
  { path: 'signup', component: SignupComponent },
  { path: 'orders', component: MyOrdersComponent},

  
  { path: 'viewproduct', component: ViewProductComponent, canActivate: [authGuard] },
  { path: 'cart', component: ViewCartComponent, canActivate: [authGuard] }

];
