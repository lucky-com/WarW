package com.war.event;

import com.war.registry.ModItems;
import com.war.skill.WindSwordSkill;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import org.lwjgl.glfw.GLFW;


public class useU {
    private static boolean wasUKeyPressed = false; // 记录上一帧 'U' 键的状态

    public static void use_u(){
        // 注册客户端每一帧结束时的事件
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            // 获取当前 Minecraft 客户端实例
            Minecraft mc = Minecraft.getInstance();


            // 确保客户端处于游戏中（焦点在窗口上），以防止后台运行时误触
            // 这一步可选，取决于你的需求
            // if (mc.isWindowFocused()) {

            // 获取当前窗口句柄
            long windowHandle = mc.getWindow().getWindow();

            // 查询 'U' 键的当前状态 (GLFW_PRESS 或 GLFW_RELEASE)
            int currentState = GLFW.glfwGetKey(windowHandle, GLFW.GLFW_KEY_U);

            // 如果当前是按下状态，且上一帧不是按下状态，则表示刚刚按下
            if (currentState == GLFW.GLFW_PRESS && !wasUKeyPressed) {
                handleUKeyPress(mc);
                wasUKeyPressed = true; // 更新状态，标记为已按下
            }
            // 如果当前是释放状态，且上一帧是按下状态，则按键被松开
            else if (currentState == GLFW.GLFW_RELEASE && wasUKeyPressed) {
                wasUKeyPressed = false; // 更新状态，标记为已松开
            }
            // }

            // 注意：如果取消了 isWindowFocused 的注释，当窗口失去焦点时，按键将不会被检测到。
        });
    }
    private static void handleUKeyPress(Minecraft client) {
        // 1. 获取当前玩家
        if (client.player != null) { // 确保玩家对象存在
            // 2. 获取主手持有的物品栈
            ItemStack mainHandStack = client.player.getMainHandItem();

            // 3. 检查物品栈是否为空
            if (!mainHandStack.isEmpty()) {
                // 4. 获取物品并进行比较
                if (mainHandStack.getItem() == ModItems.WIND_SWORD) {

                    // 在这里放置你想要执行的逻辑
                }
            }
        }
    }
}
