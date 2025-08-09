package com.example.changelayoutscreenfordifferentscreen

data class Foo(
    val id: Int,
    val title: String,
    val icon: Int,
    val description: String
) {
    companion object {
        val foos: List<Foo> = listOf(
            Foo(
                1,
                "Title 1",
                R.drawable.baseline_personal_video_24,
                "Lorem Ipsum is simply dummy text of the printing and typesetting industry."
            ),
            Foo(
                2,
                "Title 2",
                R.drawable.baseline_personal_video_24,
                "Lorem Ipsum is simply dummy text of the printing and typesetting industry."
            ),
            Foo(
                3,
                "Title 3",
                R.drawable.baseline_personal_video_24,
                "Lorem Ipsum is simply dummy text of the printing and typesetting industry."
            ),
            Foo(
                4,
                "Title 4",
                R.drawable.baseline_personal_video_24,
                "Lorem Ipsum is simply dummy text of the printing and typesetting industry."
            ),
            Foo(
                5,
                "Title 5",
                R.drawable.baseline_personal_video_24,
                "Lorem Ipsum is simply dummy text of the printing and typesetting industry."
            )
        )
    }

}
