package com.game.enums;

/**
 * PlayerType。
 *
 * <p>由 Excel 配置生成：{@code enum.xlsx} / Sheet {@code PlayerType}。</p>
 */
public enum PlayerType {
  /**
   * 普通玩家
   */
  NORMAL(1),

  /**
   * 自动玩家
   */
  AUTO(2),

  /**
   * 锁定玩家
   */
  LOCKED(3);

  private final int value;

  PlayerType(int value) {
    this.value = value;
  }

  public int getValue() {
    return value;
  }
}
