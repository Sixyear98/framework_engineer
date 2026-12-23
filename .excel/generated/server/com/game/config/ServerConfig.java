package com.game.config;

import com.framework.common.config.annotation.ConfigField;
import java.lang.String;
import lombok.Getter;

/**
 * ServerConfig。
 *
 * <p>由 Excel 配置生成：{@code properties.xlsx} / Sheet {@code Server}。</p>
 */
@Getter
public final class ServerConfig {
  /**
   * 游戏名称
   */
  @ConfigField("game.name")
  private String gameName = "";

  /**
   * 游戏端口
   */
  @ConfigField("game.port")
  private int gamePort = 0;

  /**
   * 是否开启
   */
  @ConfigField("game.open")
  private boolean gameOpen = false;

  /**
   * 最大玩家数
   */
  @ConfigField("game.maxPlayers")
  private int gameMaxPlayers = 0;

  public ServerConfig() {
  }
}
