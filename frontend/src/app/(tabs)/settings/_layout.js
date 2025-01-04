import { Stack } from 'expo-router'

const StackLayout = () => {
    return (
        <Stack>
            <Stack.Screen
                name="index"
                options={{
                    title: "Settings",
                    headerTitleStyle: {
                        fontSize: 20, // Adjust the font size to make it bigger
                        fontWeight: 'bold', // Optional: make it bold
                    },
                }}
            />
        </Stack>
    )

}

export default StackLayout