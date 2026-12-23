package com.game.config;

import com.framework.common.config.ConfigManager;
import com.framework.common.config.annotation.ConfigInfo;
import java.lang.Class;
import java.lang.Override;

/**
 * CityConfigManager。
 *
 * <p>由 Excel 配置生成：{@code xml.xlsx} / Sheet {@code City}。</p>
 */
@ConfigInfo(
    path = "config/city.xml"
)
public final class CityConfigManager extends ConfigManager<CityConfig> {
  private static final CityConfigManager INSTANCE = new CityConfigManager();

  private CityConfigManager() {
  }

  public static CityConfigManager getInstance() {
    return INSTANCE;
  }

  @Override
  protected Class<CityConfig> getMapping() {
    return CityConfig.class;
  }

  @Override
  protected void onElement(CityConfig element) {
  }

  @Override
  protected void check() {
  }
}
