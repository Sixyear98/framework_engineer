package com.game.config;

import com.framework.common.config.annotation.ConfigField;
import lombok.Getter;

/**
 * ServerConfig。
 *
 * <p>由 Excel 配置生成：{@code properties.xlsx} / Sheet {@code Server}。</p>
 */
@Getter
public final class ServerConfig {
  /**
   * 是否开启
   */
  @ConfigField("game.open")
  private boolean gameOpen = false;

  public ServerConfig() {
  }
}
