
package curp;
import javax.swing.JOptionPane;


public class curp {
  String nombre;
    String apellidoP;
    String apellidoM;
    char sexo;
    String estado;
    String curp;
    char a, b;
    int Dia, Año, Mes;
      
    
    
  public curp(){
      curp = "";
     nombre ="";
     apellidoP="";
     apellidoM ="";
     sexo = ' ';
     estado ="";
     Dia=0;Año=0;Mes=0;
      char a,b;   
        
    }
     
    
    public void getFecha(String a, String b,String c){
        Dia= Integer.parseInt(a);
        Mes=Integer.parseInt(b);
        Año= Integer.parseInt(c);
        
       // JOptionPane.showMessageDialog(null,"la fecha es"+Dia+"/"+Mes+"/"+Año);
    } 
    public void getsexo(char radio){
        this.sexo = radio;
    }
    public void getEstado( String  boxEstado){
        estado= boxEstado;
    }
    
    public void getNombre(String a,String b, String c){
        nombre =a.toUpperCase();// convertir myusculas
        apellidoP =b.toUpperCase();
        apellidoM=c.toUpperCase();
    }
    public void curpgen(){
        char [] abc={'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'Ñ', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
        this.Año = Año;
        char c1 =apellidoP.charAt(0);//primer caracter del apellido
        char c2 =0;
        for( int i =1;i<apellidoP.length();i++){
             char l = apellidoP.charAt(i);
              if(l=='A'||l=='E'||l=='I'||l=='O'||l=='U'){
              c2 =l;
              break;
        }
       }
        char c3 = apellidoM.charAt(0);
        char c4 =nombre.charAt(0);
        String year = String.valueOf(Año);
        char c5 = year.charAt(2);
        char c6 = year.charAt(3);
        String month= String.valueOf(Mes);
        char c7 =0;
        char c8 =0;
        
        if(Mes<10){
             c7='0';
             c8 =month.charAt(0);
        }else{
            c7 = month.charAt(0);
            c8 = month.charAt(1);
            
        }
        String day= String.valueOf(Dia);
        char c9 =0;
        char c10 =0;
        if(Dia<10){
         c9 = '0';
         c10=day.charAt(0);
        }else{
           c9 = day.charAt(0);
            c10 = day.charAt(1); 
        }
        char c11 = sexo;
        
        entidadfederativa(estado);
        
        char c12 =a;
        char c13=b;
        char c14=0;
        for( int i =1;i<apellidoP.length();i++){
             char l = apellidoP.charAt(i);
              if(l !='A'&& l !='E'&& l !='I'&& l !='O'&& l !='U'){ // se excluyen vocales
              c14 =l;
              break;
        }
       }
      char c15 =0;
        for( int i =1;i<apellidoM.length();i++){
             char l = apellidoM.charAt(i);
              if(l !='A'&& l !='E'&& l !='I'&& l !='O'&& l !='U'){ // se excluyen vocales
              c15 =l;
              break;
        }
       }
        char c16=0;
        for( int i =1;i<nombre.length();i++){
             char l =nombre.charAt(i);
              if(l !='A'&& l !='E'&& l !='I'&& l !='O'&& l !='U'){ // se excluyen vocales
              c16 =l;
              break;
        }
       }
          String c17 ="";
        if(Año<2000){
           c17+=(int)(Math.random()*(9+1));
           
       }else{
           int x=(int)(Math.random()*(122-97)+97);
           c17+=(char)x;
       }
        int c18 =(int)(Math.random()*(9));
        
        
        curp = c1 +""+ c2+""+c3+""+c4+""+c5+""+c6+""+c7+"" + c8+""+c9+""+c10+""+c11+""
                +c12+""+c13+""+c14+""+c15+""+c16+""+c17+""+c18;
        
        curp = curp.toUpperCase();
        JOptionPane.showMessageDialog(null, curp);
    }
     public String getCurp() {
        curpgen();
        return curp;
      
    }
        /*int numero = (int)(Math.random()*9+1);// crea numero diferente 
        String n = String.valueOf(numero);
        
        char c17 = n.charAt(0);
        numero = (char)(Math.random()*'A'+'Z');
        String be = String.valueOf(numero);
        char c18= be.charAt(0);
        */
        
        
        
    
    public void entidadfederativa(String boxestadonc){
        
        estado = estado.toLowerCase();
        
        
        switch(estado){
            
            case "aguascalientes" :
                a ='a';
                b='s';
                break;
                
            case "baja California" :  
                a ='b';
                b='c';
                break;
          
            case "baja California Sur" :
                a ='b';
                b='s';
          break;
            case  "campeche":
                a ='c';
                b='c';
          break;
            case"coahuila":
                a ='c';
                b='l';
          break;
            case"colima":
                a ='c';
                b='m';
          break;
            case "chiapas":
                a ='c';
                b='s';
          break;
            case "chihuahua":
                a ='c';
                b='h';
          break;
            case "ciudad de Mexico":
                a ='d';
                b='f';
          break;
            case "durango":
                a ='d';
                b='g';
          break;
            case "guanajuato":
                a ='g';
                b='t';
          break;
            case "guerrero":
                a ='g';
                b='r';
          break;
            case "hidalgo":
                a ='h';
                b='g';
          break;
            case "jalisco":
                a ='j';
                b='c';
          break;
            case "mexico":
                a ='m';
                b='c';
          break;
            case "michoacan":
                a ='m';
                b='n';
          break;
            case "morelos":
                a ='m';
                b='s';
          break;
            case "nayarit":
                a ='n';
                b='t';
          break;
            case "nuevo Leon":
                a ='n';
                b='l';
          break;
            case "oaxaca":
                a ='o';
                b='c';
          break;
            case "puebla":
                a ='p';
                b='l';
          break;
            case "quretaro":
                a ='q';
                b='t';
          break;
            case"quintana Roo":
                a ='q';
                b='r';
          break;
            case"san Luis Potosi":
                a ='s';
                b='p';
          break;
            case"sinaloa":
                a ='s';
                b='l';
          break;
            case"sonora":
                a ='s';
                b='r';
          break;
            case"tabasco":
                a ='t';
                b='c';
          break;
            case"tamaulipas":
                a ='t';
                b='s';
          break;
            case"tlaxcala":
                a ='t';
                b='l';
          break;
            case"veracruz":
                a ='v';
                b='z';
          break;
            case"yucatan":
                a ='y';
                b='n';
          break;
            case"zacatecas":
                a ='z';
                b='s';
                break;
            case "nacido en el extranjero":
                a='n';
                b='e';
                break;
            default:
                break;
                
        }
        
    }      
    public static void main(String[] args) {
       generarcurp op= new generarcurp (); 
       op.setLocationRelativeTo(null);
       op.setTitle("CURP");
       op.setVisible(true);
      
    } 

}
