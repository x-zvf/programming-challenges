a,b,m;main(c){for(;(c=getchar())>97;b+=6,c>m?m=c:0)c=(c/4+2+c/121*2)%6,a+=6-(a+c)%6;printf("%d\n%d",a,b-m);}
