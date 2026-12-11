package com.thana;

import com.thana.ggb.GGBConstruction;
import com.thana.ggb.utils.XMLParser;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;

public class Main {

    public static void main(String[] args) throws ParserConfigurationException, IOException, SAXException {
        Document document = XMLParser.parse(args[0]);
        GGBConstruction ggb = XMLParser.ggbParse(document);
        ggb.mapToAsy();

        System.out.println("------------------------------");
        System.out.println(ggb.compileToAsy());
    }
}