package com.game.config;

import java.lang.Integer;
import java.lang.String;
import java.util.List;
import java.util.Map;
import lombok.Getter;

/**
 * PlayerConfig。
 *
 * <p>由 Excel 配置生成：{@code json.xlsx} / Sheet {@code Player}。</p>
 */
@Getter
public final class PlayerConfig {
  /**
   * 玩家名称
   */
  private String name = "";

  /**
   * 标签
   */
  private List<Integer> tags = List.of();

  /**
   * 属性加成
   */
  private Map<String, Integer> attrs = Map.of();

  public PlayerConfig() {
  }
}
