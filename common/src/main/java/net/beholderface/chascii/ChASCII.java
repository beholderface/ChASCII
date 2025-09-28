package net.beholderface.chascii;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class ChASCII {
    public static final String MOD_ID = "chascii";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    public static void init() {
        LOGGER.info("""
                \ncheese
                    _--"-.
                 .-"      "-.
                |""--..      '-.
                |      ""--..   '-.
                |.-. .-".    ""--..".
                |'./  -_'  .-.      |
                |      .-. '.-'   .-'
                '--..  '.'    .-  -.
                     ""--..   '_'   :
                           ""--..   |
                                 ""-'""");
    }
}
