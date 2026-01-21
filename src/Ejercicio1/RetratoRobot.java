package Ejercicio1;

import java.util.ArrayList;
import java.util.Objects;

public class RetratoRobot {
	
	private ArrayList<String> pelo = new ArrayList<String>();
	private ArrayList<String> ojos = new ArrayList<>();
	private ArrayList<String> orejasNariz = new ArrayList<>();
	private ArrayList<String> boca = new ArrayList<>();
	private ArrayList<String> barbilla = new ArrayList<>();
	
	public RetratoRobot(ArrayList<String> pelo, ArrayList<String> ojos, ArrayList<String> orejasNariz,
			ArrayList<String> boca, ArrayList<String> barbilla) {
		this.pelo = pelo;
		this.ojos = ojos;
		this.orejasNariz = orejasNariz;
		this.boca = boca;
		this.barbilla = barbilla;
		//pelo
		pelo.add("WWWWWWWWW");
		pelo.add("\\\\\\//////");
		pelo.add("\"|||||||\"");
		pelo.add("|||||||||");
		//ojos
		ojos.add("| o   o |");
		ojos.add("|-(· ·)-|");
		ojos.add("|-(o o)-|");
		ojos.add("| \\   / |");
		//ojosNariz
		orejasNariz.add("@   J   @");
		orejasNariz.add("{   \"   }");
		orejasNariz.add("[   j   ]");
		orejasNariz.add("<   -   >");
		//boca
		boca.add("|  ===  |");
		boca.add("|   -   |");
		boca.add("|  ---  |");
		boca.add("|  ___  |");
		//barbilla
		barbilla.add("\\_______/");
		barbilla.add("\\,,,,,,,/");
	}

	public ArrayList<String> getPelo() {
		return pelo;
	}

	public void setPelo(ArrayList<String> pelo) {
		this.pelo = pelo;
	}

	public ArrayList<String> getOjos() {
		return ojos;
	}

	public void setOjos(ArrayList<String> ojos) {
		this.ojos = ojos;
	}

	public ArrayList<String> getOrejasNariz() {
		return orejasNariz;
	}

	public void setOrejasNariz(ArrayList<String> orejasNariz) {
		this.orejasNariz = orejasNariz;
	}

	public ArrayList<String> getBoca() {
		return boca;
	}

	public void setBoca(ArrayList<String> boca) {
		this.boca = boca;
	}

	public ArrayList<String> getBarbilla() {
		return barbilla;
	}

	public void setBarbilla(ArrayList<String> barbilla) {
		this.barbilla = barbilla;
	}
	
	String[] rasgos;
	
	public String[] getRasgos() {
		return rasgos;
	}
	
	public void setRasgos(String[] rasgos) {
		this.rasgos = rasgos;
		
	}

	@Override
	public int hashCode() {
		return Objects.hash(barbilla, boca, ojos, orejasNariz, pelo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RetratoRobot other = (RetratoRobot) obj;
		return Objects.equals(barbilla, other.barbilla) && Objects.equals(boca, other.boca)
				&& Objects.equals(ojos, other.ojos) && Objects.equals(orejasNariz, other.orejasNariz)
				&& Objects.equals(pelo, other.pelo);
	}

	@Override
	public String toString() {
		return "RetratoRobot [pelo=" + pelo + ", ojos=" + ojos + ", orejasNariz=" + orejasNariz + ", boca=" + boca
				+ ", barbilla=" + barbilla + "]";
	}
	
	

}
