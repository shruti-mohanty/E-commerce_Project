// import { inject } from '@angular/core';
// import { CanActivateFn, Router } from '@angular/router';
// import { AuthService } from './auth.service';

// export const authGuard: CanActivateFn = () => {

//   const auth = inject(AuthService);
//   const router = inject(Router);

//   if (auth.isLoggedIn()) {  
//     return true;
//   } else {
//     router.navigate(['/login']);
//     return false;
//   }
// };


import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from './auth.service';

export const authGuard: CanActivateFn = () => {

  const auth = inject(AuthService);
  const router = inject(Router);

  console.log("Guard check:", auth.getToken());

  if (auth.isLoggedIn()) {
    return true;
  } else {
    router.navigate(['/login']);
    return false;
  }
};