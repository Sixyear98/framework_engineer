package com.game.config;

import java.lang.String;
import lombok.Getter;

/**
 * PlayerConfig。
 *
 * <p>由 Excel 配置生成：{@code json.xlsx} / Sheet {@code Player}。</p>
 */
@Getter
public final class PlayerConfig {
  /**
   * 玩家ID
   */
  private int id = 0;

  /**
   * 玩家名称
   */
  private String name = "";

  public PlayerConfig() {
  }
}
