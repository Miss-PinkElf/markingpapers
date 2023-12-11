package com.example.markingpapers.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result {

    Integer code;
    String msg;
    Object data;
    public static Result success()
    {
        return new Result(1,"success",null);
    }
    public static Result success(String msg,Object obj)
    {
        return new Result(1,msg,obj);
    }
    public static Result success(Object obj)
    {
        return new Result(1,"success",obj);
    }
    public static Result error(String msg)
    {
        return new Result(0,msg,null);
    }


}
