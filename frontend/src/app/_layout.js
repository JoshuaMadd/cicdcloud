import { Stack } from 'expo-router';
import { MD3DarkTheme, MD3LightTheme, PaperProvider, adaptNavigationTheme } from "react-native-paper";
import { DarkTheme as NavigationDarkTheme, DefaultTheme as NavigationDefaultTheme, ThemeProvider } from "@react-navigation/native";
import merge from "deepmerge";

import { Colors } from "../constants/Colors";

//THEMING
const customDarkTheme = { ...MD3DarkTheme, colors: Colors.dark };
const customLightTheme = { ...MD3LightTheme, colors: Colors.light };

const { LightTheme, DarkTheme } = adaptNavigationTheme({
  reactNavigationLight: NavigationDefaultTheme,
  reactNavigationDark: NavigationDarkTheme,
});

const CombinedLightTheme = merge(LightTheme, customLightTheme);
const CombinedDarkTheme = merge(DarkTheme, customDarkTheme);

import { useTheme } from "../hooks/useTheme";
import {StatusBar} from "expo-status-bar";

//Navigation


export default function RootLayout() {


  const { colorScheme } = useTheme()
  const paperTheme = colorScheme === "dark" ? CombinedDarkTheme : CombinedLightTheme;

  return (
      <PaperProvider theme={paperTheme}>
        <StatusBar style={colorScheme === "dark" ? "light" : "dark"} />
        <ThemeProvider value={paperTheme}>
          <Stack>
              {/* Main Tab Navigation */}
              <Stack.Screen
                  name="(tabs)"
                  options={{
                      headerShown: false,
                  }}
              />
              {/* Add your new screen here */}
          </Stack>
        </ThemeProvider>
      </PaperProvider>
  )
}