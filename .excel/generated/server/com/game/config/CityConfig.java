package com.game.config;

import java.lang.String;
import lombok.Getter;

/**
 * CityConfig。
 *
 * <p>由 Excel 配置生成：{@code xml.xlsx} / Sheet {@code City}。</p>
 */
@Getter
public final class CityConfig {
  /**
   * 城市ID
   */
  private int id = 0;

  /**
   * 城市名称
   */
  private String name = "";

  /**
   * 等级
   */
  private int level = 0;

  public CityConfig() {
  }
}
