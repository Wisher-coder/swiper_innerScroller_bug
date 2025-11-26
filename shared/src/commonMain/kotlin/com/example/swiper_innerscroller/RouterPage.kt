package com.example.swiper_innerscroller

import com.tencent.kuikly.core.annotations.Page
import com.tencent.kuikly.core.base.*
import com.tencent.kuikly.core.views.*
import com.example.swiper_innerscroller.base.BasePager
import com.tencent.kuikly.core.layout.FlexDirection
import com.tencent.kuikly.core.views.compose.SliderPage

@Page("router", supportInLocal = true)
internal class RouterPage : BasePager() {
    override fun body(): ViewBuilder {
        val ctx = this
        return {
            attr {
                backgroundColor(Color.WHITE)
                flex(1f)
            }

            SliderPage {
                attr {
                    flex(1f)
                    // 1. 竖向滚动
                    isHorizontal = false
                    // 2. 禁止自动轮播
                    loopPlayIntervalTimeMs = 0
                    // 3. 每一项铺满屏幕高度
                    pageItemHeight = pagerData.pageViewHeight
                    pageItemWidth = pagerData.pageViewWidth

                    width(pagerData.pageViewWidth)
                    height(pagerData.pageViewHeight)

                    initSliderItems(listOf(1, 2, 3)) { item ->
                        Scroller {
                            attr {
                                scrollEnable(true)
                                bouncesEnable(false)
                                flexDirection(FlexDirection.COLUMN)
                                width(pagerData.pageViewWidth)
                                height(pagerData.pageViewHeight)
                                nestedScroll(
                                    KRNestedScrollMode.SELF_FIRST, KRNestedScrollMode.SELF_FIRST
                                )
                            }

                            View {
                                attr {
                                    backgroundColor(
                                        if (item == 1) Color(0x40FF0000)
                                        else if (item == 2) Color(
                                            0x4000FF00
                                        )
                                        else Color(0x400000FF)
                                    )
                                    width(pagerData.pageViewWidth)
                                    height(pagerData.pageViewHeight * 3)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
