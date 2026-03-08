package com.shopping.entity.dto;

import com.shopping.entity.bo.AccountBo;
import lombok.Data;

@Data
public class OpenShopDto {
    AccountBo accountBo;
    String shopName;
}
