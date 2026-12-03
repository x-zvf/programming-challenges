f[999],j=3,a=1,b=1,s,S=1;main(i){while(~scanf("%d",&i))f[i]++;while(*f=i=999,j--){while(--i)S=f[i]>f[S]?i:S,s=f[i]&&f[i]<f[s]?i:s;a*=S,b*=s,s=f[s]=f[S]=0;}printf("%d\n%d",a,b);}
