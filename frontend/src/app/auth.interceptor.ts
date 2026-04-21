// import { HttpInterceptorFn } from '@angular/common/http';
// import { AuthService } from './auth.service';
// import { inject } from '@angular/core';

// export const authInterceptor: HttpInterceptorFn = (req, next) => {
//   const auth = inject(AuthService);

//   if (auth.token) {
//     const newReq = req.clone({
//       setHeaders: {
//         Authorization: `Bearer ${auth.token}`
//       }
//     });

//     return next(newReq);
//   }

//   return next(req);
// };



import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { AuthService } from './auth.service';

export const authInterceptor: HttpInterceptorFn = (req, next) => {

  const auth = inject(AuthService);
  const token = auth.getToken();

  if (token) {
    const newReq = req.clone({
      setHeaders: {
        Authorization: `Bearer ${token}`
      }
    });
    return next(newReq);
  }

  return next(req);
};