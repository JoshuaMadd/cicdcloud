import { useState, useEffect } from "react";
import { useRouter, useGlobalSearchParams } from "expo-router";
import { useColorScheme } from 'react-native';


export const useTheme = () => {
    const router = useRouter();
    const { colorScheme: globalColorScheme } = useGlobalSearchParams();
    const [localColorScheme, setLocalColorScheme] = useState(
        globalColorScheme || "dark",
    );

    useEffect(() => {
        if (globalColorScheme && globalColorScheme !== localColorScheme) {
            setLocalColorScheme(globalColorScheme);
        }
    }, [globalColorScheme]);

    const toggleTheme = () => {
        const newScheme = localColorScheme === "light" ? "dark" : "light";
        setLocalColorScheme(newScheme);
        router.setParams({ colorScheme: newScheme });
    };

    const setThemeDark = () => {
        const newScheme = "dark"
        setLocalColorScheme(newScheme);
        router.setParams({ colorScheme: newScheme });
    };

    const setThemeLight = () => {
        const newScheme = "light"
        setLocalColorScheme(newScheme);
        router.setParams({ colorScheme: newScheme });
    };

    const setSystemTheme = () => {
        setLocalColorScheme(globalColorScheme);
        router.setParams({ colorScheme: globalColorScheme });
    };

    return { toggleTheme, setThemeLight, setThemeDark, setSystemTheme, colorScheme: localColorScheme };
};