/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import jakarta.annotation.sql.DataSourceDefinition;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.annotation.FacesConfig;

/**
 *
 * @author Admib
 */
@DataSourceDefinition(
        name = "java:app/jdbc/quanlysp",
        className = "com.mysql.cj.jdbc.MysqlDataSource",
        url = "jdbc:mysql://localhost:3306/quanlysp",
        user = "root",
        password = ""
)
@FacesConfig
@ApplicationScoped
public class CauHinhKetNoiJSF {

}
