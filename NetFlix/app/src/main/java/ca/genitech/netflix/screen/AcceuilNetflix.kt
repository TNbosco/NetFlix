package ca.genitech.netflix.screen

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Subscriptions
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import ca.genitech.netflix.R
import ca.genitech.netflix.data.Data
import ca.genitech.netflix.model.FilmNetflix
import ca.genitech.netflix.ui.theme.NoirNetflix
import ca.genitech.netflix.ui.theme.RougeNetflix


data class TabBarItem(
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val badgeAmount: Int? = null
)


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AcceuilNetflix(navController: NavController) {
    // setting up the individual tabs
    val homeTab = TabBarItem(title = "Acceuil", selectedIcon = Icons.Filled.Home, unselectedIcon = Icons.Outlined.Home)
    val alertsTab = TabBarItem(title = "Recherche", selectedIcon = Icons.Filled.Search, unselectedIcon = Icons.Outlined.Search, )
    val settingsTab = TabBarItem(title = "Mon Netflix", selectedIcon = Icons.Filled.Settings, unselectedIcon = Icons.Outlined.Settings, badgeAmount = 0)

    // creating a list of all the tabs
    val tabBarItems = listOf(homeTab, alertsTab, settingsTab)

    var selectedTabIndex by rememberSaveable {
        mutableIntStateOf(0)
    }


    val scrollState = rememberScrollState()

    BackHandler(enabled = true) {
        // Ne rien faire ou afficher un dialogue de confirmation
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(tabBarItems[selectedTabIndex].title,
                    fontSize = 30.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    Image(painter = painterResource(id = R.drawable.n),
                        contentDescription = null,
                        modifier = Modifier.size(50.dp))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                ),
                actions = {
                    IconButton(onClick = { /* Handle action */ },) {
                        Icon(Icons.Default.Download,
                            contentDescription = "Download",tint = Color.White)
                    }

                    IconButton(onClick = { /* Handle action */ },) {
                        Icon(Icons.Default.Notifications,
                            contentDescription = "Download",tint = Color.White)
                    }
                }
            )
        },
        bottomBar = {
            TabView(tabBarItems, onItemSelected = {
                selectedTabIndex = it
            })
        } ,
        content = { innerPadding ->
            Column(modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(scrollState)) {

                when(selectedTabIndex) {
                    0 -> AcceuilView(navController)

                    1 -> RechercheView(navController)

                    2 -> MonNetflixView()

                    else -> Text("Page inconnue")
                }
            }
        },
        containerColor = NoirNetflix
    )
}

@Composable
fun AcceuilView(navController: NavController){
    ListeFilmItem(navController,modifier = Modifier,
        titre = "Meilleurs choix pour vous aujourd'hui",
        content = Data.listFilmTop5)

    ListeFilmItem(navController,modifier = Modifier,
        titre = "Films visuellement remarquables",
        content = Data.listFilm6a15)

    ListeFilmItem(navController,modifier = Modifier,
        titre = "Films d'actions",
        content = Data.listFilm16a21)
}


@Composable
fun RechercheView(navController: NavController) {
    var query by rememberSaveable { mutableStateOf("") }
    val films = Data.getFilmsParTitre(titre = query)

    Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
        TextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .clip(RoundedCornerShape(8.dp)),
            placeholder = { Text("Rechercher un film", color = Color.Gray) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray) },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.DarkGray,
                unfocusedContainerColor = Color.DarkGray,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = RougeNetflix
            )
        )

        Column(modifier = Modifier.fillMaxWidth()) {
            films.forEach { film ->
                FilmCard(navController, film)
            }
        }
    }
}

@Composable
fun MonNetflixView() {
    val context = LocalContext.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Option 1: Parler à un service client
        Box(
            modifier = Modifier
                .weight(1f)
                .height(160.dp)
                .clip(RoundedCornerShape(25.dp))
                .background(Color(0xFFE5E5E5))
                .clickable {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:1234567890")
                    }
                    context.startActivity(intent)
                }
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = null,
                    tint = Color.Red,
                    modifier = Modifier.size(50.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Parler à un\nservice client",
                    color = Color.Black,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp
                )
            }
        }

        // Option 2: Changer son Abonnement
        Box(
            modifier = Modifier
                .weight(1f)
                .height(160.dp)
                .clip(RoundedCornerShape(25.dp))
                .background(Color(0xFFE5E5E5))
                .clickable {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.netflix.com/youraccount"))
                    context.startActivity(intent)
                }
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(Color.Red),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(35.dp)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Changer son\nAbonnement",
                    color = Color.Black,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp
                )
            }
        }
    }
}

@Composable
fun ListeFilmItem(navController: NavController, modifier: Modifier, titre: String, content: List<FilmNetflix>){
    Row(modifier.fillMaxWidth().padding(20.dp)) {
        Column {
            Text(titre, color = Color.White, fontSize = 20.sp,)
            Spacer(modifier = Modifier.size(20.dp))
            LazyRow(
                modifier = modifier.fillMaxWidth(),
            ) {
                items(content) { item ->
                    Box(modifier = Modifier.clickable {
                        navController.navigate("detail/${item.id}")
                    }) {
                        Image(painter = painterResource(id = item.image),
                            contentDescription = null,
                            modifier = Modifier
                                .size(width = 150.dp, height = 200.dp)
                                .shadow(
                                    elevation = 8.dp,
                                    shape = RoundedCornerShape(12.dp),
                                    clip = false
                                )
                                .clip(RoundedCornerShape(8.dp))
                                ,
                            contentScale = ContentScale.FillWidth)

                    }

                    Spacer(modifier = Modifier.size(20.dp))
                }
            }
        }

    }
}


@Composable
fun FilmCard(navController: NavController, film: FilmNetflix) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .clickable {
                    navController.navigate("detail/${film.id}")
                },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = film.image),
                contentDescription = null,
                modifier = Modifier
                    .size(width = 100.dp, height = 150.dp)
                    .shadow(
                        elevation = 8.dp,
                        shape = RoundedCornerShape(12.dp),
                        clip = false
                    )
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.FillWidth
            )

            Column(
                modifier = Modifier.padding(start = 16.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text("Titre: ${film.titre}", color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.size(10.dp))
                Text("Genre: ${film.genre}", color = Color.Gray)
                Text("Année: ${film.annee}", color = Color.Gray)
                Spacer(modifier = Modifier.size(10.dp))
                HorizontalDivider(Modifier, DividerDefaults.Thickness, color = Color.Gray)
            }

    }
}

@Composable
fun TabView(tabBarItems: List<TabBarItem>, onItemSelected: (Int) -> Unit) {
    var selectedTabIndex by rememberSaveable {
        mutableIntStateOf(0)
    }

    NavigationBar(containerColor = Color.Transparent) {
        tabBarItems.forEachIndexed { index, tabBarItem ->
            NavigationBarItem(
                selected = selectedTabIndex == index,
                onClick = {
                    selectedTabIndex = index
                    onItemSelected(index)
                },
                icon = {
                    TabBarIconView(
                        isSelected = selectedTabIndex == index,
                        selectedIcon = tabBarItem.selectedIcon,
                        unselectedIcon = tabBarItem.unselectedIcon,
                        title = tabBarItem.title,
                    )
                },
                label = {Text(tabBarItem.title)},
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = RougeNetflix,
                    selectedTextColor = Color.White,
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray,
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TabBarIconView(
    isSelected: Boolean,
    selectedIcon: ImageVector,
    unselectedIcon: ImageVector,
    title: String,
    badgeAmount: Int? = null
) {
    BadgedBox(badge = { TabBarBadgeView(badgeAmount) }) {
        Icon(
            imageVector = if (isSelected) {selectedIcon} else {unselectedIcon},
            contentDescription = title
        )
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun TabBarBadgeView(count: Int? = null) {
    if (count != null && count > 0) {
        Badge {
            Text(count.toString())
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AcceuilNetflixPreview() {
    AcceuilNetflix(navController = NavController(LocalContext.current))
}
