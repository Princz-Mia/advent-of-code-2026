package com.mia_princz.aoc.common.day01.enterprise.framework.config;

import com.mia_princz.aoc.common.day01.enterprise.framework.exception.EnterpriseRuntimeException;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

public class EnterpriseXmlConfigurationPropertiesLoader {

    private static final String DEFAULT_ENTERPRISE_CONFIGURATION_XML = """
            <?xml version="1.0" encoding="UTF-8"?>
            <enterprise-configuration xmlns="urn:north-pole:supply-chain:dusty-shed:v1">
                <property name="topKSelectionCardinality" value="3"/>
                <property name="inputBufferSizeInBytes" value="65536"/>
                <property name="synergyLevel" value="MAXIMUM"/>
                <property name="blockchainEnabled" value="soon"/>
            </enterprise-configuration>
            """;

    private EnterpriseXmlConfigurationPropertiesLoader() {}

    public static EnterpriseConfigurationProperties loadDefaultConfiguration() {
        try {
            var factory = DocumentBuilderFactory.newInstance();
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            Document document = factory.newDocumentBuilder().parse(
                    new ByteArrayInputStream(DEFAULT_ENTERPRISE_CONFIGURATION_XML.strip().getBytes(StandardCharsets.UTF_8))
            );
            NodeList propertyNodes = document.getElementsByTagName("property");
            HashMap<String, String> properties = new HashMap<>();
            for (int i = 0; i < propertyNodes.getLength(); i++) {
                var element = (org.w3c.dom.Element) propertyNodes.item(i);
                properties.put(element.getAttribute("name"), element.getAttribute("value"));
            }
            return new EnterpriseConfigurationProperties(properties);
        } catch (Exception e) {
            throw new EnterpriseRuntimeException("XML configuration is not production ready.");
        }
    }
}
