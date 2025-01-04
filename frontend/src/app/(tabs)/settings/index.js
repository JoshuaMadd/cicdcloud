import { StyleSheet, View } from "react-native";
import { Button, Text } from "react-native-paper";
import { useTheme } from "../../../hooks/useTheme";

const Index = () => {
    const { toggleTheme } = useTheme();

    return (
        <View style={{ margin: 16 }}>
            <Button icon="repeat" mode="outlined" onPress={ toggleTheme }>
                Toggle theme
            </Button>
        </View>
    );
};

export default Index;