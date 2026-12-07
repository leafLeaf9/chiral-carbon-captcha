package com.leaf.service;

import com.leaf.entity.dto.ChiralCarbonCaptchaDTO;
import com.leaf.entity.query.ChiralCarbonCaptchaQuery;

/**
 * @author leaf <53334104+leafleaf9@users.noreply.github.com>
 * @date 2022/12/03
 */

public interface ChiralCarbonCaptchaService {

	ChiralCarbonCaptchaDTO getChiralCarbonCaptcha(ChiralCarbonCaptchaQuery query);
}
