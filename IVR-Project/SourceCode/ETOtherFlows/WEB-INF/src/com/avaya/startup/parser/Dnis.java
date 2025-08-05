package com.avaya.startup.parser;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlValue;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "dnis"
})
@XmlRootElement(name = "DNISROUTER")
public class Dnis {
	 @XmlElement(name = "DNIS")
	 protected List<Dnis.MarketType> dnis;
	 
	 public List<Dnis.MarketType> getMarketType() {
	      if (dnis == null) {
	        dnis = new ArrayList<Dnis.MarketType>();
	      }
	      return this.dnis;
	 }
	 
	 @XmlAccessorType(XmlAccessType.FIELD)
	 @XmlType(name = "", propOrder = {
	      "value"
	 })
	 public static class MarketType {
		 @XmlValue
	     protected String value;
	     @XmlAttribute
	     protected String market;
	     
		public String getValue() {
			return value;
		}
		public void setValue(String value) {
			this.value = value;
		}
		public String getMarket() {
			return market;
		}
		public void setMarket(String market) {
			this.market = market;
		}
	 }
}
