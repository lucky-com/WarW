package com.war.event;

import com.war.item.WindSword;
import com.war.skill.WindSwordSkill;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class AllTimer {

    public static int WIND_SWORD_USEU_TIMER = 0;

    public static void all_timer(){
        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            WIND_SWORD_USEU_TIMER+=1;
            if(WIND_SWORD_USEU_TIMER>10000)WIND_SWORD_USEU_TIMER=10000;
            if(WindSword.isNoPower){WIND_SWORD_USEU_TIMER=0;WindSword.isNoPower=false;}

        });
    }
}
