m[99999],w,a,b,x,y,n;main(u){while(~(x=getchar()))x>10?m[n++]=x&1:w||(w=n);while(n--)for(y=n%w+1;y--;)for(x=w-n%w;--x;)if(m[n]&m[u=n+y*w+x]&m[n+x*w-y]&m[u+x*w-y])b++,a+=!y;printf("%d\n%d",a,b);}
