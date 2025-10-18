package com.example.springcloud.entity;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * (Payment)实体类
 *
 * @author makejava
 * @since 2022-03-27 17:52:41
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Payment implements Serializable {
    private static final long serialVersionUID = -67856428840390310L;
    /**
     * ID
     */
    private Long id;

    private String serial;

}

