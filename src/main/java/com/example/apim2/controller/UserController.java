package com.example.apim2.controller;

import com.example.apim2.business.UserBusiness;
import com.example.apim2.entity.UserEntity;
import dto.acountapi.LoginRequest;
import dto.acountapi.Token;
import dto.acountapi.User;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Controller;

import static com.example.apim2.mapper.UserMapper.toDto;
import static com.example.apim2.mapper.UserMapper.toEntity;

@Controller
@Path("/account")
public class UserController {

    private final UserBusiness userBusiness;

    public UserController(UserBusiness userBusiness) {
        this.userBusiness = userBusiness;
    }

    @POST
    @Path("/register")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response register(User user) {
        try {
            this.userBusiness.registerUser(toEntity(user));
            return Response.status(Response.Status.CREATED).entity(user).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Internal server error\"}")
                    .build();
        }
    }

    @POST
    @Path("/login")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(LoginRequest request) {


            UserEntity entity = new UserEntity();
            entity.setEmail(request.getEmail());
            entity.setPassword(request.getPassword());

            String tokenString = this.userBusiness.login(entity);

            Token tokenResponse = new Token();
            tokenResponse.setToken(tokenString);

            return Response.ok(tokenResponse).build();

    }

    @POST
    @Path("/validate")
    @Consumes(MediaType.TEXT_PLAIN)
    @Produces(MediaType.APPLICATION_JSON)
    public Response validateToken(String token) {
        boolean isValid = this.userBusiness.isTokenValid(token);

        if (isValid) {

            return Response.ok("{\"valid\": true}").build();
        } else {
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
    }

    @GET
    @Path("/{userId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getUserById(@PathParam("userId") String userId) {
        try {
            UserEntity userEntity = this.userBusiness.getUserById(userId);
            return Response.ok(toDto(userEntity)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"User not found\"}")
                    .build();
        }
    }

    @PUT
    @Path("/{userId}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateUser(@PathParam("userId") String userId, User user) {
        try {
            UserEntity updatedUserEntity = this.userBusiness.updateUser(userId, toEntity(user));
            return Response.ok(toDto(updatedUserEntity)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"User not found\"}")
                    .build();
        }
    }

    @DELETE
    @Path("/{userId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteUser(@PathParam("userId") String userId) {
        try {
            this.userBusiness.deleteUser(userId);
            return Response.ok("{\"message\": \"User deleted successfully\"}").build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"User not found\"}")
                    .build();
        }
    }
}