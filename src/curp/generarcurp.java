package curp;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.swing.JOptionPane;
import clase.Conexion;
import java.sql.*;

public class generarcurp extends javax.swing.JFrame {
    
    public generarcurp() {
        initComponents();
        
    }
curp c = new curp ();
String a = ""; 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Sexo = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        estadonc = new javax.swing.JLabel();
        txt_name = new javax.swing.JTextField();
        txt_apellidop = new javax.swing.JTextField();
        txt_apellidom = new javax.swing.JTextField();
        txt_dia = new javax.swing.JSpinner();
        txt_mes = new javax.swing.JSpinner();
        txt_año = new javax.swing.JSpinner();
        txt_estado = new javax.swing.JComboBox<>();
        guardar = new javax.swing.JButton();
        salir = new javax.swing.JButton();
        txt_sexo = new javax.swing.JComboBox<>();
        Vaciar = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        txt_Imprimir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("¿NO TE SABES TU CURP? VERIFICALO");

        jLabel2.setText("Nombre(s):");

        jLabel3.setText("Apellido paterno:");

        jLabel4.setText("Apellido materno:");

        jLabel5.setText("LUGAR  Y FECHA DE NACIMIENTO");

        jLabel6.setText("Dia");

        jLabel7.setText("Mes");

        jLabel8.setText("Año");

        estadonc.setText("Estado de nacimiento:");

        txt_name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_nameActionPerformed(evt);
            }
        });

        txt_apellidop.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_apellidopActionPerformed(evt);
            }
        });

        txt_apellidom.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_apellidomActionPerformed(evt);
            }
        });

        txt_dia.setModel(new javax.swing.SpinnerNumberModel(1, 1, 31, 1));

        txt_mes.setModel(new javax.swing.SpinnerNumberModel(1, 1, 12, 1));

        txt_año.setModel(new javax.swing.SpinnerNumberModel(1920, 1920, 2023, 1));

        txt_estado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "AGUASCALIENTES", "BAJA CALIFORNIA", "BAJA CALIFORNIA SUR", "CAMPECHE", "COAHUILA", "COLIMA", "CHIAPAS", "CHIHUAHUA", "CIUDAD DE MEXICO", "DURGANGO", "GUANAJUATO", "GUERRERO", "HIDALGO", "JALISCO", "MEXICO", "MICHOACAN", "MORELOS", "NAYARIT", "NUEVO LEON", "OAXACA", "PUEBLA", "QUERETARO", "QUINTANA ROO", "SAN LUIS POTOSI", "SINALOA", "SONORA", "TABASCO", "TAMAULIPAS", "TLAXCALA", "VERACRUZ", "YUCATAN", "ZACATECAS", "NACIDO EN EL EXTRANJERO" }));
        txt_estado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_estadoActionPerformed(evt);
            }
        });

        guardar.setText("Guardar datos");
        guardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                guardarActionPerformed(evt);
            }
        });

        salir.setText("Salir");
        salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salirActionPerformed(evt);
            }
        });

        txt_sexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mujer", "Hombre" }));
        txt_sexo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_sexoActionPerformed(evt);
            }
        });

        Vaciar.setText("Vaciar base de datos");
        Vaciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VaciarActionPerformed(evt);
            }
        });

        jLabel9.setText("Sexo:");

        txt_Imprimir.setText("Imprimir");
        txt_Imprimir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_ImprimirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(98, 98, 98)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabel3)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(txt_apellidop, javax.swing.GroupLayout.DEFAULT_SIZE, 228, Short.MAX_VALUE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel4)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txt_apellidom, javax.swing.GroupLayout.DEFAULT_SIZE, 227, Short.MAX_VALUE)
                                .addComponent(txt_name))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(estadonc)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_sexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_estado, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(Vaciar, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txt_Imprimir)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(guardar)
                            .addComponent(salir))
                        .addContainerGap(38, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(jLabel6)
                        .addGap(80, 80, 80)
                        .addComponent(jLabel7)
                        .addGap(81, 81, 81)
                        .addComponent(jLabel8))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txt_dia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(44, 44, 44)
                                .addComponent(txt_mes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(17, 17, 17)))
                        .addGap(32, 32, 32)
                        .addComponent(txt_año, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txt_apellidop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txt_apellidom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txt_name, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(55, 55, 55)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_dia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_año, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_mes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_sexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(estadonc)
                    .addComponent(txt_estado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(guardar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(salir))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Vaciar)
                            .addComponent(txt_Imprimir))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txt_apellidopActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_apellidopActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_apellidopActionPerformed

    private void txt_apellidomActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_apellidomActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_apellidomActionPerformed

    private void guardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_guardarActionPerformed
        // Datos guardar
      
       
       c.getNombre(txt_name.getText(),txt_apellidop.getText(),txt_apellidom.getText());
       c.getFecha(txt_dia.getValue().toString(),txt_mes.getValue().toString(),txt_año.getValue().toString());
       c.getEstado((String) txt_estado.getSelectedItem());
       a = (String) txt_sexo.getSelectedItem();
      // c.getsexo(getsexo());
       c.getsexo(getsexo(a));
       c.curpgen();
       
       String nombre, apellidop, apellidom, dia, mes, año, sexo, estado, curp;
       nombre = txt_name.getText().trim();
       apellidop = txt_apellidop.getText().trim();
       apellidom = txt_apellidom.getText().trim();
       dia = txt_dia.getValue().toString();
       mes = txt_mes.getValue().toString();
       año = txt_año.getValue().toString();
       sexo = txt_sexo.getSelectedItem().toString();
       estado = txt_estado.getSelectedItem().toString();
       curp = c.getCurp();
       
      
       try {
           Connection cn3 = Conexion.conectar();
           PreparedStatement pst3 = cn3.prepareStatement("insert into curp values (?,?,?,?,?,?,?,?,?,?)");
           pst3.setInt(1,0);
           pst3.setString(2, nombre);
           pst3.setString(3, apellidop);
           pst3.setString(4,apellidom);
           pst3.setString(5,dia);
           pst3.setString(6,mes);
           pst3.setString(7,año);
           pst3.setString(8,sexo);
           pst3.setString(9,estado);
           pst3.setString(10,curp);
           pst3.executeUpdate();
           cn3.close();
           
       } catch (SQLException e){
           System.err.println("Error en guardar a base de datos. ");
           JOptionPane.showMessageDialog(null, "Datos gurdados correctamente. ");
       }
       //limpiar despues de guard
       
       txt_name.setText("");
       txt_apellidop.setText("");
       txt_apellidom.setText("");
     
    }//GEN-LAST:event_guardarActionPerformed

    private void salirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salirActionPerformed
        // codigo salir
        System.exit(0);
    }//GEN-LAST:event_salirActionPerformed

    private void txt_estadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_estadoActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_txt_estadoActionPerformed

    private void txt_nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_nameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_nameActionPerformed

    private void txt_sexoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_sexoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_sexoActionPerformed

    private void VaciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VaciarActionPerformed
        try {
            Connection cn4 = Conexion.conectar();
            
            PreparedStatement pst4 = cn4.prepareStatement("Delete from curp");
            pst4.executeUpdate();
            JOptionPane.showMessageDialog(null, "Base de datos eliminada. ");
				
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar base de datos :/ ");
        }
    }//GEN-LAST:event_VaciarActionPerformed

    private void txt_ImprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_ImprimirActionPerformed
        Document documento = new Document();
	
	try {
		//user.home se personalisa segun el usario
		String ruta = System.getProperty("user.home");
		
		// "/desktop/" es para impirmir en el escritorio
                
                
		PdfWriter.getInstance(documento, new FileOutputStream( ruta + "/OneDrive/"+ "/Escritorio/" + txt_name.getText().trim() + ".pdf"));
		
                Paragraph parrafo = new Paragraph();
                parrafo.setAlignment(Chunk.ALIGN_CENTER);
                parrafo.add("\n NachBarn \n");
                parrafo.setFont(FontFactory.getFont("Tahoma", 18, Font.BOLD, BaseColor.BLACK));
		//lo siguiente es solocion para dos bibliotecas diferentes pero con mismo nombre ya que se ocupa de java y de itext
		//remplazar  BennerPdf por el nombre tal cual de la imagen a agregar y agregar .jpg al final
		com.itextpdf.text.Image header = com.itextpdf.text.Image.getInstance("src/imagen/Logo.png");
		
		//cambiar numeros para el tamaño de la imagen 650 largo, 1000 escala
		header.scaleToFit(200,200);
		header.setAlignment(Chunk.ALIGN_CENTER);
		
		//crear parrafor para el docuento
		Paragraph parrafo2 = new Paragraph();
                parrafo2.setAlignment(Paragraph.ALIGN_CENTER);
		//add es para lo que quieres que imprima en texto
		parrafo2.add("\n \n Curp \n \n");
		//dentro de getFont es para tipo de letra, tamaño,tipo de texto despues de poner Font.(negrita(BOLD),normal) y color
		parrafo2.setFont(FontFactory.getFont("Arial", 14, Font.NORMAL, BaseColor.BLACK));
		
		documento.open(); //abrir documento
		documento.add(header);//imprimir de encabezado la imagen
		documento.add(parrafo); //imprimir lo que se escribio en parrafo 
		documento.add(parrafo2);
                
		//cambiar tabla por el nombre de la interfaz y el numero por la cantidad de columnas
		//Nota: cada columna seria para imprimir informacion diferente segun la interfaz 
		PdfPTable tabla = new PdfPTable(1);
		tabla.addCell("Curp");
                /*c.curpgen();
                String curp;
                curp = c.retCurp();*/
		try {
			
			Connection cn = Conexion.conectar();
                        
			//Nota: lo siguiente es para la informacion de la interfaz imprimirla a la columna
			//esta parte checar por que cambia segun como tengamos la interfal lo siguiente ejemplo
			//IDcliente es la variable despues de select se toma variables de interfaz  a tomar 
			PreparedStatement pst = cn.prepareStatement("select Curp from curp");
			ResultSet rs = pst.executeQuery();
			//el if y ciclo es para ejecutar guardar interfaz a cada columna
			if(rs.next()) {
				do {
					//Nota: se pone segun la cantidad de colunas y varia el numero dependiendo eso
					tabla.addCell(rs.getString(1));
					
				}while (rs.next());
				
				documento.add(tabla);
			}
			//se creo un segunto parrafo para que no se amontone la informacion para separar curp y en otro toda la informacion que se agrego para crearlo
			Paragraph parrafo3 = new Paragraph();
			parrafo3.setAlignment(Paragraph.ALIGN_CENTER);
			parrafo3.add("\n \n Datos \n \n");
			parrafo3.setFont(FontFactory.getFont("Sans", 10, Font.NORMAL, BaseColor.BLACK));
			
			documento.add(parrafo3);
			
			PdfPTable tabla2 = new PdfPTable(9);
			tabla2.addCell("ID");
                        tabla2.addCell("Nombre");
                        tabla2.addCell("ApellidoP");
                        tabla2.addCell("ApellidoM");
                        tabla2.addCell("Dia");
                        tabla2.addCell("Mes");
                        tabla2.addCell("Año");
                        tabla2.addCell("Sexo");
                        tabla2.addCell("Estado");
			
			try {
				Connection cn2 = Conexion.conectar();
				//ejemplo checar esta parte segun interfaz
				PreparedStatement pst2 = cn2.prepareStatement("select ID, Nombre, ApellidoP, ApellidoM,Dia, Mes, Año, Sexo, Estado from curp");
				ResultSet rs2 = pst2.executeQuery();
				
				if(rs2.next()) {
					do {
						tabla2.addCell(rs2.getString(1));
                                                tabla2.addCell(rs2.getString(2));
                                                tabla2.addCell(rs2.getString(3));
                                                tabla2.addCell(rs2.getString(4));
                                                tabla2.addCell(rs2.getString(5));
                                                tabla2.addCell(rs2.getString(6));
                                                tabla2.addCell(rs2.getString(7));
                                                tabla2.addCell(rs2.getString(8));
                                                tabla2.addCell(rs2.getString(9));
                                                
					}while(rs2.next());
					documento.add(tabla2);
					
				}
			} catch (SQLException e) {
				System.err.print("Error al obtener informacion." + e);
			}
			
		} catch (SQLException e) {
			System.err.print("Error al obtener datos. " + e);
		}
		documento.close();
		JOptionPane.showConfirmDialog(null,"Reporte creado creado correctamente");
                
	} catch (DocumentException | IOException e) {
            
		System.err.print("Error en PDf o ruta de imagen. " + e);
                JOptionPane.showConfirmDialog(null, "Error al crear pdf");
	}
    }//GEN-LAST:event_txt_ImprimirActionPerformed
public char getsexo(String a){
    char sex = ' ';
    switch(a){
        case "Hombre":
            sex = 'H';
            break;
        case "Mujer":
            sex = 'M';
            break;
    }
    return sex;
}
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(generarcurp.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new generarcurp().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static javax.swing.ButtonGroup Sexo;
    private javax.swing.JButton Vaciar;
    private javax.swing.JLabel estadonc;
    private javax.swing.JButton guardar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton salir;
    private javax.swing.JButton txt_Imprimir;
    private javax.swing.JTextField txt_apellidom;
    private javax.swing.JTextField txt_apellidop;
    private javax.swing.JSpinner txt_año;
    private javax.swing.JSpinner txt_dia;
    public static javax.swing.JComboBox<String> txt_estado;
    private javax.swing.JSpinner txt_mes;
    private javax.swing.JTextField txt_name;
    public static javax.swing.JComboBox<String> txt_sexo;
    // End of variables declaration//GEN-END:variables
    
}
