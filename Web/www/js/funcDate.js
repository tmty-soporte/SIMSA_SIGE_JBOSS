function diferenciaDias(sCom,sSol,sDiff)
{   
 var fi = sCom.value;
 var ff = sSol.value;
 var f1 = fi.split('/')
   f1[1]=f1[1]-1
var f2 = ff.split('/')
f2[1]=f2[1]-1
var ff1=new Date(f1[2],f1[1],f1[0]);
var ff2=new Date(f2[2],f2[1],f2[0]);
var dd=Date.parse(ff2)-Date.parse(ff1);
var dd=(Math.round((Date.parse(ff2)-Date.parse(ff1))/(24*60*60*1000))*1)
 document.
  return dd; 
}