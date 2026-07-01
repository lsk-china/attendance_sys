package com.lsk.attendance.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lsk.attendance.model.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    @Select("select id, name, distance(face, :queryFace) as score from user order by score desc limit 1")
    User queryFace(@Param("queryFace") float[] queryFace);
}
