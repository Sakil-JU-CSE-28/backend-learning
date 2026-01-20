package com.example.rest;

import com.example.entity.ToDo;
import com.example.service.ToDoService;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import java.util.logging.Logger;

@Path("todo")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ToDoRest {

    private static final Logger logger = Logger.getLogger(ToDoRest.class.getName());

    @Inject
    ToDoService toDoService;

    @Path("health")
    @GET
    public Response health(){
        return Response.ok().build();
    }

    @Path("create")
    @POST
    public Response create(ToDo toDo){
        logger.info("Inside create todo");
        toDoService.create(toDo);
        return Response.ok(toDo).build();
    }

    @Path("update")
    @PUT
    public ToDo update(ToDo toDo){
        return toDoService.update(toDo);
    }

    @Path("{id}")
    @GET
    public ToDo getById(@PathParam("id") Long id){
        return toDoService.findById(id);
    }

    @Path("get-all")
    @GET
    public List<ToDo> getAll(){
        return toDoService.getAll();
    }

    @Path("change-status")
    @POST
    public Response markAsDone(@QueryParam("id") Long id){
        ToDo toDo = toDoService.findById(id);
        boolean currentStatus = toDo.isCompleted();
        toDo.setCompleted(!currentStatus);
        toDoService.update(toDo);
        return Response.ok(toDo).build();
    }

}
