package com.game.config;

import com.framework.common.config.ConfigManager;
import com.framework.common.config.annotation.ConfigInfo;
import java.lang.Class;
import java.lang.Override;

/**
 * PlayerConfigManager。
 *
 * <p>由 Excel 配置生成：{@code json.xlsx} / Sheet {@code Player}。</p>
 */
@ConfigInfo(
    path = "config/player.json"
)
public final class PlayerConfigManager extends ConfigManager<PlayerConfig> {
  private static final PlayerConfigManager INSTANCE = new PlayerConfigManager();

  private PlayerConfigManager() {
  }

  public static PlayerConfigManager getInstance() {
    return INSTANCE;
  }

  @Override
  protected Class<PlayerConfig> getMapping() {
    return PlayerConfig.class;
  }

  @Override
  protected void onElement(PlayerConfig element) {
  }

  @Override
  protected void check() {
  }
}
