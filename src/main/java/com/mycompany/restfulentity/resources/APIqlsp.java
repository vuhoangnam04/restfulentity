/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.restfulentity.resources;

import entity.Products;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admib
 */
@Path("qlsp")
public class APIqlsp {
    @PersistenceContext(unitName = "PO")
    private EntityManager em;
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Products> getAll()
    {
        List<Products> dssp =new ArrayList<>();
        dssp =em.createNamedQuery("Products.findAll",Products.class).getResultList();
        return dssp;
    }
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Transactional
    public void insert (Products p)
    {
        em.persist(p);
    }
    @DELETE
    @Path("/{id}")
    @Transactional
    public void xoa(@PathParam ("id") int id )
    {
        Products p=em.find(Products.class, id);
        em.remove(p);
    }
    
}
