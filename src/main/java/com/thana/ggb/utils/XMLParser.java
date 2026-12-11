package com.thana.ggb.utils;

import com.thana.ggb.GGBConstruction;
import com.thana.ggb.objects.*;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.print.Doc;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class XMLParser {

    private static DocumentBuilderFactory FACTORY = DocumentBuilderFactory.newInstance();

    static {
        FACTORY.setNamespaceAware(true);
        FACTORY.setValidating(false);
        FACTORY.setAttribute(
                "http://java.sun.com/xml/jaxp/properties/schemaLanguage",
                "http://www.w3.org/2001/XMLSchema"
        );
    }

    public static Document parse(String path) throws ParserConfigurationException, IOException, SAXException {
        DocumentBuilder builder = FACTORY.newDocumentBuilder();
        File file = new File(path);
        return builder.parse(file);
    }

    public static Document parse(InputStream stream) throws ParserConfigurationException, IOException, SAXException {
        DocumentBuilder builder = FACTORY.newDocumentBuilder();
        return builder.parse(stream);
    }

    public static GGBConstruction ggbParse(Document document) {
        // element parse
        Element construction = (Element) document.getElementsByTagName("construction").item(0);
        NodeList elements = construction.getElementsByTagName("element");
        GGBConstruction ggb = new GGBConstruction();

        for (int i = 0; i < elements.getLength(); i++) {
            Element e = (Element) elements.item(i);

            String type = e.getAttribute("type");
            if (type.equals("point")) {
                GGBPoint point = GGBPoint.parsePoint(e);
                System.out.println("Successfully parse obj: " + point);
                ggb.addPoints(point);
            }
            if (type.equals("segment")) {
                GGBSegment segment = GGBSegment.parseSegment(e);
                System.out.println("Successfully parse obj: " + segment);
                ggb.addSegments(segment);
            }
            if (type.equals("conic")) {
                GGBConic conic = GGBConic.parseConic(e);
                System.out.println("Successfully parse obj: " + conic);
                ggb.addConics(conic);
            }
            if (type.equals("polygon")) {
                GGBPolygon polygon = GGBPolygon.parsePolygon(e);
                System.out.println("Successfully parse obj: " + polygon);
                ggb.addPolygons(polygon);
            }
        }

        // command parse
        NodeList commands = construction.getElementsByTagName("command");
        for (int i = 0; i < commands.getLength(); i++) {
            Element e = (Element) commands.item(i);

            // segment
            if (e.getAttribute("name").equals("Segment")) {
                Element out = (Element) e.getElementsByTagName("output").item(0);
                Element in = (Element) e.getElementsByTagName("input").item(0);

                String segLabel = out.getAttribute("a0");
                String p1 = in.getAttribute("a0");
                String p2 = in.getAttribute("a1");

                p1 = LabelHelper.cleanLabel(p1);
                p2 = LabelHelper.cleanLabel(p2);

                GGBSegment segment = ggb.findSegmentWithLabel(segLabel);

                if (segment != null) {
                    segment.setEndpoints(p1, p2);
                    System.out.println("Successfully applied command for segment: " + segLabel);
                }
                else {
                    System.out.println("Failed to parse segment command: " + segLabel);
                }
            }

            // polygon
            if (e.getAttribute("name").equals("Polygon")) {
                Element out = (Element) e.getElementsByTagName("output").item(0);
                Element in = (Element) e.getElementsByTagName("input").item(0);

                String getter = in.getAttribute("a2");
                boolean isRegular = true;
                int vertices = 0;
                try {
                    vertices = Integer.parseInt(getter);
                }
                catch (Exception ignored) {
                    isRegular = false;
                }

                String poly = out.getAttribute("a0");

                // regular polygon
                List<GGBSegment> segmentList = new ArrayList<>();
                List<String> pointList = new ArrayList<>();

                if (isRegular) {
                    for (int j = 1; j <= vertices; j++) {
                        String segName = LabelHelper.cleanLabel(out.getAttributes().item(j).getNodeValue());
                        segmentList.add(ggb.findSegmentWithLabel(segName));
                    }

                    // initial points
                    String aa = in.getAttribute("a0");
                    String bb = in.getAttribute("a1");
                    pointList.add(aa); pointList.add(bb);

                    for (int j = vertices+1; j < out.getAttributes().getLength(); j++) {
                        pointList.add(LabelHelper.cleanLabel(out.getAttributes().item(j).getNodeValue()));
                    }

                    int n = segmentList.size();
                    for (int j = 0; j < n; j++) {
                        GGBSegment seg = segmentList.get(j);
                        String p1 = pointList.get(j);
                        String p2 = pointList.get((j + 1) % n);

                        p1 = LabelHelper.cleanLabel(p1);
                        p2 = LabelHelper.cleanLabel(p2);

                        seg.setEndpoints(p1, p2);
                    }
                    System.out.println("Successfully applied command for polygon: " + poly);
                }

                // polygon from segments
                else {
                    for (int j = 1; j < out.getAttributes().getLength(); j++) {
                        String segName = LabelHelper.cleanLabel(out.getAttributes().item(j).getNodeValue());
                        segmentList.add(ggb.findSegmentWithLabel(segName));
                    }
                    for (int j = 0; j < in.getAttributes().getLength(); j++) {
                        pointList.add(LabelHelper.cleanLabel(in.getAttributes().item(j).getNodeValue()));
                    }

                    if (segmentList.size() != pointList.size()) continue;
                    int n = segmentList.size();

                    for (int j = 0; j < n; j++) {
                        GGBSegment seg = segmentList.get(j);
                        String p1 = pointList.get(j);
                        String p2 = pointList.get((j + 1) % n);

                        p1 = LabelHelper.cleanLabel(p1);
                        p2 = LabelHelper.cleanLabel(p2);

                        seg.setEndpoints(p1, p2);
                    }
                    System.out.println("Successfully applied command for polygon: " + poly);
                }
            }

            // circle
            if (e.getAttribute("name").equals("Circle")) {
                Element out = (Element) e.getElementsByTagName("output").item(0);
                Element in = (Element) e.getElementsByTagName("input").item(0);

                String conicLabel = out.getAttribute("a0");
                GGBConic conic = ggb.findConicWithLabel(conicLabel);

                if (conic.getConicType() == ConicType.CIRCLE) {
                    GGBCircle circle = new GGBCircle(conic);

                    // 2 inputs
                    if (in.getAttributes().getLength() == 2) {
                        String a0 = in.getAttribute("a0");
                        String a1 = in.getAttribute("a1");

                        a0 = LabelHelper.cleanLabel(a0);

                        // center
                        circle.setCenter(a0);

                        // circle centered at a0 with radius a1
                        if (ParsingUtil.isDouble(a1)) {
                            double d = Double.parseDouble(a1);
                            circle.setRadius(d);
                        }

                        // circle centered at a0 passing through a1
                        else {
                            String newA1 = LabelHelper.cleanLabel(a1);
                            circle.setAnotherPoint(newA1);
                        }

                        System.out.println("Successfully applied command for circle: " + conicLabel);
                    }

                    // 3 inputs
                    if (in.getAttributes().getLength() == 3) {
                        String a0 = in.getAttribute("a0");
                        String a1 = in.getAttribute("a1");
                        String a2 = in.getAttribute("a2");

                        a0 = LabelHelper.cleanLabel(a0);
                        a1 = LabelHelper.cleanLabel(a1);
                        a2 = LabelHelper.cleanLabel(a2);

                        circle.setPoints(new String[]{a0, a1, a2});

                        System.out.println("Successfully applied command for circle: " + conicLabel);
                    }

                    ggb.addCircles(circle);
                }
            }
        }

        return ggb;
    }
}
