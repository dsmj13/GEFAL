import { Injectable } from '@angular/core';
import { ActivatedRouteSnapshot, CanActivate, Router, RouterStateSnapshot, UrlTree } from '@angular/router';
import { Observable } from 'rxjs';
import { AuthService } from 'src/app/shared/services/auth.service';

@Injectable({
  providedIn: 'root'
})
export class AuthGuard implements CanActivate {
constructor(private authService: AuthService, private router: Router) {}

  canActivate(
    route: ActivatedRouteSnapshot,
    state: RouterStateSnapshot): Observable<boolean | UrlTree> | Promise<boolean | UrlTree> | boolean | UrlTree {
      const expectedRoles = route.data['roles'] as string[];
     if (this.authService.isTokenExpired()) {
      return this.router.parseUrl('/login');
    }

    const hasRole = expectedRoles.some(role => this.authService.hasRole(role));
    return hasRole ? true : this.router.parseUrl('/forbidden');
  }

}
