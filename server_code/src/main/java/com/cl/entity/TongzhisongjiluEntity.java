package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


@TableName("tongzhisongjilu")
public class TongzhisongjiluEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public TongzhisongjiluEntity() {
		
	}
	
	public TongzhisongjiluEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			e.printStackTrace();
		}
	}
	
	@TableId(type = IdType.AUTO)
	private Long id;
	private String tongzhibianhao;
	private String zhanghao;
	private String shouji;
	private String yishengzhanghao;
	private String songjizhuangtai;
	private Integer chongshicishu;
	private Date zuichongsongshijian;
	private String songjineirong;
	private String cuowuxinxi;
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date songjishijian;
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	public void setTongzhibianhao(String tongzhibianhao) {
		this.tongzhibianhao = tongzhibianhao;
	}
	public String getTongzhibianhao() {
		return tongzhibianhao;
	}
	public void setZhanghao(String zhanghao) {
		this.zhanghao = zhanghao;
	}
	public String getZhanghao() {
		return zhanghao;
	}
	public void setShouji(String shouji) {
		this.shouji = shouji;
	}
	public String getShouji() {
		return shouji;
	}
	public void setYishengzhanghao(String yishengzhanghao) {
		this.yishengzhanghao = yishengzhanghao;
	}
	public String getYishengzhanghao() {
		return yishengzhanghao;
	}
	public void setSongjizhuangtai(String songjizhuangtai) {
		this.songjizhuangtai = songjizhuangtai;
	}
	public String getSongjizhuangtai() {
		return songjizhuangtai;
	}
	public void setChongshicishu(Integer chongshicishu) {
		this.chongshicishu = chongshicishu;
	}
	public Integer getChongshicishu() {
		return chongshicishu;
	}
	public void setZuichongsongshijian(Date zuichongsongshijian) {
		this.zuichongsongshijian = zuichongsongshijian;
	}
	public Date getZuichongsongshijian() {
		return zuichongsongshijian;
	}
	public void setSongjineirong(String songjineirong) {
		this.songjineirong = songjineirong;
	}
	public String getSongjineirong() {
		return songjineirong;
	}
	public void setCuowuxinxi(String cuowuxinxi) {
		this.cuowuxinxi = cuowuxinxi;
	}
	public String getCuowuxinxi() {
		return cuowuxinxi;
	}
	public void setSongjishijian(Date songjishijian) {
		this.songjishijian = songjishijian;
	}
	public Date getSongjishijian() {
		return songjishijian;
	}

}
