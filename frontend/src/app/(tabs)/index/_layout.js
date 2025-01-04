import { Stack } from 'expo-router'

const StackLayout = () => {
    return (
        <Stack>
            <Stack.Screen
                name="index"
                options={{
                    title: "Home",
                    headerTitleStyle: {
                        fontSize: 20, // Adjust the font size to make it bigger
                        fontWeight: 'bold', // Optional: make it bold
                    },
                }}
            />
            <Stack.Screen
                name="[movieID]"
                options={{
                    title: "Movie",
                    headerTitleStyle: {
                        fontSize: 20, // Adjust the font size to make it bigger
                        fontWeight: 'bold', // Optional: make it bold
                    },
                }}
            />
            <Stack.Screen
                name="reviewer/[reviewerID]"
                options={{
                    title: "Reviewer",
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