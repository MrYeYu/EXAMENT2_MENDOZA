
package com.modelo;

	import java.util.Date;

	import javax.persistence.Entity;
	import javax.persistence.GeneratedValue;
	import javax.persistence.GenerationType;
	import javax.persistence.Id;
	import javax.persistence.Table;
	import javax.persistence.Temporal;

	import org.eclipse.persistence.internal.jpa.parsing.TemporalLiteralNode.TemporalType;

	@Entity 
	@Table(name="tbl_Producto")
	public class TblProducto {


		@Id  
		@GeneratedValue(strategy=GenerationType.IDENTITY) 
		private int IDPRODUCTOT2;
		private String NOMBRET2;
		private double PRECIOT2;
		private double CANTIDADT2;
		private String NROLOTET2;
		private String DESCRIPCIONT2;
		private String ESTADOT2;
		private Date FECHAVENCIMT2;
		private Date FECHAFABRIT2;
		
		
		public int getIDPRODUCTOT2() {
			return IDPRODUCTOT2;
		}
		public void setIDPRODUCTOT2(int IDPRODUCTOT2) {
			this.IDPRODUCTOT2 = IDPRODUCTOT2;
		}
		public String getNOMBRET2() {
			return NOMBRET2;
		}
		public void setNOMBRET2(String NOMBRET2) {
			this.NOMBRET2 = NOMBRET2;
		}
		public double getPRECIOT2() {
			return PRECIOT2;
		}
		public void setPRECIOT2(double PRECIOT2) {
			this.PRECIOT2 = PRECIOT2;
		}
		
		public double getCANTIDADT2() {
			return CANTIDADT2;
		}
		public void setCANTIDADT2(double CANTIDADT2) {
			this.CANTIDADT2 = CANTIDADT2;
		}
		
		public String getNROLOTET2(){
			return NROLOTET2;
		}
		public void setNROLOTET2 (String NROLOTET2){
			this.NROLOTET2 = NROLOTET2;
			
		}
		
		public String getDESCRIPCIONT2() {
			return DESCRIPCIONT2;
		}
		public void setDESCRIPCIONT2(String dESCRIPCIONT2) {
			DESCRIPCIONT2 = dESCRIPCIONT2;
		}
		public String getESTADOT2() {
			return ESTADOT2;
		}
		public void setESTADOT2(String eSTADOT2) {
			ESTADOT2 = eSTADOT2;
		}
		
		public Date getFECHAVENCIMT2() {
			return FECHAVENCIMT2;
		}
		public void setFECHAVENCIMT2(Date fECHAVENCIMT2) {
			FECHAVENCIMT2 = fECHAVENCIMT2;
		}
		public Date getFECHAFABRIT2() {
			return FECHAFABRIT2;
		}
		public void setFECHAFABRIT2(Date fECHAFABRIT2) {
			FECHAFABRIT2 = fECHAFABRIT2;
		}
		
		
		
		public TblProducto(int IDPRODUCTOT2, String NOMBRET2, double PRECIOT2, double CANTIDADT2, String NROLOTET2, String DESCRIPCIONT2, String ESTADOT2, Date FECHAVENCIMT2, Date FECHAFABRIT2) {
			//super();
			this.IDPRODUCTOT2 = IDPRODUCTOT2;
			this.NOMBRET2 = NOMBRET2;
			this.PRECIOT2 = PRECIOT2;
			this.CANTIDADT2 = CANTIDADT2;
			this.NROLOTET2 = NROLOTET2;
			this.ESTADOT2 = ESTADOT2;
			this.DESCRIPCIONT2 = DESCRIPCIONT2;
			this.FECHAVENCIMT2 = FECHAVENCIMT2;
			this.FECHAFABRIT2 = FECHAFABRIT2;
		} 
		public TblProducto() {
			//super();
		}
		
}
