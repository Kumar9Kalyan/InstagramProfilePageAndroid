package com.example.instagramprofileui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun ProfileScreen(modifier: Modifier= Modifier){

    var selectedTabIndex by remember {
        mutableStateOf(0)
    }

    Column(modifier
        .fillMaxSize()
        .padding(vertical = 12.dp)) {

        TopBar("julie@cool")
        Spacer(Modifier.height(4.dp))
        ProfileSection()
        Spacer(Modifier.height(25.dp))
        ButtonSection(Modifier.fillMaxWidth())
        Spacer(Modifier.height(25.dp))
        HighlightSection(modifier = Modifier.fillMaxWidth(),listOf(
            StoryHighlight(R.drawable.img, "Besties"),
            StoryHighlight(R.drawable.img, "Sisters"),
            StoryHighlight(R.drawable.img, "Girl Gang"),
            StoryHighlight(R.drawable.img, "Roomies"),
            StoryHighlight(R.drawable.img, "Work Babes"),
            StoryHighlight(R.drawable.img, "Cousins"),
            StoryHighlight(R.drawable.img, "Soul Sisters"),
            StoryHighlight(R.drawable.img, "College Days"),
            StoryHighlight(R.drawable.img, "BFFs"),
            StoryHighlight(R.drawable.img, "Forever Us")
        ))
        Spacer(Modifier.height(10.dp))
        PostTabView(imageWithText = listOf(
            ImageWithText(painterResource(R.drawable.ic_grid),"Pics"),
            ImageWithText(painterResource(R.drawable.ic_reels),"Reels"),
            ImageWithText(painterResource(R.drawable.ic_igtv),"IgTV"),
        )) {
            selectedTabIndex = it
        }

        when(selectedTabIndex){
            0->PostSection(listOf(R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,),
                Modifier.fillMaxWidth())
            1->PostSection(listOf(R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,),
                Modifier.fillMaxWidth())
            2->PostSection(listOf(R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,R.drawable.img,),
                Modifier.fillMaxWidth())

        }
    }

}

@Composable
fun TopBar(
    name: String,
    modifier: Modifier = Modifier
){

    Row (verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceAround,
        modifier = modifier.fillMaxWidth()){

        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.Black, modifier = Modifier.size(24.dp))

        Text(name, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.Bold, fontSize = 20.sp)

        Icon(painter = painterResource(R.drawable.ic_bell), contentDescription = "Notifications", tint = Color.Black, modifier = Modifier.size(24.dp))

        Icon(painter = painterResource(R.drawable.ic_dotmenu), contentDescription = "Menu", tint = Color.Black, modifier = Modifier.size(20.dp))



    }

}

@Composable
fun ProfileSection(
    modifier: Modifier = Modifier
){

    Column(modifier.fillMaxWidth()) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            RoundImage(R.drawable.img, modifier = Modifier.weight(3f))
            Spacer(Modifier.width(16.dp))
            StatSection(modifier.weight(7f))

        }
        ProfileDescription("Julie Shaik","Exploring the world one vibe at a time.\nContent creator & good vibes dealer.\nFollow my journey on YouTube ✨","https://youtube.com/julie",listOf("Jassica","Peter","Thirumala"),45)

    }

}

@Composable
fun RoundImage(image: Int,modifier: Modifier = Modifier) {

    AsyncImage(image, contentDescription = null, modifier = modifier
        .aspectRatio(1f, true)
        .border(1.dp, Color.Gray, CircleShape)
        .padding(3.dp)
        .clip(CircleShape)
    )



}

@Composable
fun StatSection(modifier: Modifier = Modifier) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceAround,
        modifier = modifier
    ) {
        ProfileStat("109","Pics")
        ProfileStat("100M","Sounders")
        ProfileStat("900","Sounding")

    }

}

@Composable
fun ProfileStat(
    numberText: String,
    text: String,
    modifier: Modifier = Modifier) {

    Column(verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier  ) {
        Text(
            numberText,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
        Spacer(Modifier.height(4.dp))
        Text(text)
    }

}

@Composable
fun ProfileDescription(
    displayName: String,
    description: String,
    url: String,
    followedBy: List<String>,
    otherCount: Int,
    modifier: Modifier = Modifier) {

    val letterSpacing = 0.5.sp
    val lineHeight = 20.sp

    Column(modifier
        .fillMaxWidth()
        .padding(horizontal = 20.dp)) {

        Text(text = displayName,

            fontWeight = FontWeight.Bold,
            letterSpacing = letterSpacing,
            lineHeight = lineHeight)

        Text(text = description,
            letterSpacing = letterSpacing,
            lineHeight = lineHeight)
        Text(
            text = url,
            color = Color(0xFF3D3D91),
            letterSpacing = letterSpacing,
            lineHeight = lineHeight
        )
        if(followedBy.isNotEmpty()){
            Text(
                text = buildAnnotatedString {
                    val boldStyle = SpanStyle(
                        color = Color.Black,
                        fontWeight = FontWeight.Bold
                    )
                    append("Followed by ")
                    followedBy.forEachIndexed { index,name->

                        pushStyle(boldStyle)
                        append(name)
                        pop()
                        if(index<followedBy.size-1){
                            append(", ")

                        }
                    }
                    if(otherCount>2){
                        append(" and ")
                        pushStyle(boldStyle)
                        append("$otherCount others")
                    }

                },
                lineHeight = lineHeight,
                letterSpacing = letterSpacing
            )
        }

    }


}

@Composable
fun ButtonSection(modifier: Modifier = Modifier) {

    val minWidth = 95.dp
    val height = 30.dp

    Row(
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        ActionButton(Modifier
            .defaultMinSize(minWidth)
            .height(height),"Following", Icons.Default.KeyboardArrowDown)
        ActionButton(Modifier
            .defaultMinSize(minWidth)
            .height(height),"Message", null)
        ActionButton(Modifier
            .defaultMinSize(minWidth)
            .height(height),"Email", null)
        ActionButton(Modifier
            .defaultMinSize(minWidth)
            .height(height),null, Icons.Default.KeyboardArrowDown)

    }

}

@Composable
fun ActionButton(modifier: Modifier = Modifier,text: String? = null,icon: ImageVector? = null) {

    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .border(1.dp, Color.Gray, RoundedCornerShape(5.dp))
            .padding(6.dp)
    ) {
        if(text != null){
            Text(
                text = text,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )
        }
        if(icon != null){
            Icon(
                icon,
                null,
                tint = Color.Black
            )
    }
    }
    
}

@Composable
fun HighlightSection(modifier: Modifier = Modifier,highlight: List<StoryHighlight>) {

    LazyRow(modifier = modifier) {

        items(highlight.size){
            Column(horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(end = 15.dp)) {
                    RoundImage(
                        highlight[it].image,
                        Modifier.size(70.dp)
                    )
                Text(
                    text = highlight[it].text,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center
                )
            }
        }

    }

}

@Composable
fun PostTabView(modifier: Modifier = Modifier,imageWithText: List<ImageWithText>,onTabSelected:(selectedIndex: Int)-> Unit) {

    var selectedTabIndex by remember {
        mutableStateOf(0)
    }

    val inactiveColor = Color(0xFF777777)

    TabRow(selectedTabIndex = selectedTabIndex,
        modifier,
            Color.Transparent,
        Color.White
        ) {

        imageWithText.forEachIndexed {index,item->

            Tab(
                selected = selectedTabIndex == index,
                selectedContentColor = Color.White,
                unselectedContentColor = inactiveColor,
                onClick = {
                    selectedTabIndex = index
                    onTabSelected(index)
                }
            ) {
                Icon(
                    painter = item.image,
                    contentDescription = item.text,
                    tint = if(selectedTabIndex == index) Color.White else inactiveColor,
                    modifier = Modifier
                        .padding(10.dp)
                        .size(20.dp)
                )
            }

        }

    }

}

@Composable
fun PostSection(posts: List<Int>, modifier: Modifier = Modifier) {

    LazyVerticalGrid(GridCells.Fixed(3),modifier.scale(1.01f)) {

        items(posts.size){
            AsyncImage(
                posts[it],
                null,
                contentScale =  ContentScale.Fit,
                modifier =  Modifier.aspectRatio(1f).border(width = 1.dp, color = Color.White)
            )
        }

    }


}